import Inimigos.Inimigo;
import java.util.Scanner;
import java.util.function.Supplier;

public class EventoBatalha implements Evento {

    private static final Scanner scanner = new Scanner(System.in);

    private final Supplier<Inimigo> criadorInimigo;
    private final String descricaoEncontro;

    public EventoBatalha(Supplier<Inimigo> criadorInimigo) {
        this(criadorInimigo, null);
    }

    public EventoBatalha(Supplier<Inimigo> criadorInimigo, String descricaoEncontro) {
        if (criadorInimigo == null) {
            throw new IllegalArgumentException("O criador de inimigo não pode ser nulo.");
        }
        this.criadorInimigo = criadorInimigo;
        this.descricaoEncontro = descricaoEncontro;
    }

    @Override
    public void executar(Personagem jogador) {
        Inimigo inimigo = criadorInimigo.get();

        System.out.println("\n=========================================");
        System.out.println("Evento: Batalha contra " + inimigo.getNome());
        System.out.println("=========================================");
        if (descricaoEncontro != null && !descricaoEncontro.isEmpty()) {
            System.out.println(descricaoEncontro);
        } else {
            System.out.println("Um " + inimigo.getNome() + " aparece no seu caminho.");
        }

        combater(jogador, inimigo);
    }

    /**
     * Executa o combate por turnos entre o jogador e qualquer Inimigo.
     * Retorna true se o jogador venceu e false se foi derrotado.
     */
    public static boolean combater(Personagem jogador, Inimigo inimigo) {
        InimigoCombatenteAdapter alvo = new InimigoCombatenteAdapter(inimigo);
        int rodada = 1;

        while (jogador.estaVivo() && alvo.estaVivo()) {
            System.out.println("\n-----------------------------------------");
            System.out.println("Rodada " + rodada);
            System.out.println("Herói: " + jogador.getNome() + " | Vida: " + jogador.getVidaAtual() + "/" + jogador.getVidaMaxima()
                    + (jogador instanceof Mago ? " | Mana: " + ((Mago) jogador).getManaAtual() + "/" + ((Mago) jogador).getManaMaxima() : "")
                    + " | Defesa: " + jogador.getDefesa());
            System.out.println("Inimigo: " + inimigo.getNome() + " | Vida: " + alvo.getVidaAtual() + "/" + inimigo.getVidaMax());
            System.out.println("-----------------------------------------");

            while (true) {
                System.out.println("Escolha a sua ação:");
                if (jogador instanceof Guerreiro) {
                    System.out.println("1 - Ataque básico (espada)");
                    System.out.println("2 - Golpe pesado (prepara ou desfere 3x de dano)");
                    System.out.println("3 - Postura defensiva (+3 de defesa por 4 turnos)");
                } else if (jogador instanceof Mago) {
                    System.out.println("1 - Ataque básico (cajado)");
                    System.out.println("2 - Bola de fogo (dano alto, gasta 20 de mana)");
                    System.out.println("3 - Meditar (recuperar 10 de mana)");
                }
                System.out.println("4 - Usar item do inventário");

                System.out.print("Sua ação (1 a 4): ");
                int opcao = lerOpcao(1, 4);

                if (opcao == 4) {
                    if (jogador.getInventario().abrirMenu(jogador)) {
                        break;
                    }
                    System.out.println();
                    continue;
                }

                executarAcaoJogador(jogador, alvo, opcao);
                break;
            }

            if (!alvo.estaVivo()) {
                System.out.println("\n" + inimigo.getNome() + " caiu derrotado. Você venceu a batalha.");
                System.out.println("=========================================\n");
                return true;
            }

            System.out.println("\nTurno de " + inimigo.getNome() + "...");
            int vidaInimigoAntes = inimigo.getVidaAtual();
            int danoInimigo = inimigo.agir();

            if (!inimigo.estaVivo()) {
                System.out.println(inimigo.getNome() + " foi destruído pela própria ação.");
                if (danoInimigo > 0) {
                    aplicarDanoAoJogador(jogador, inimigo, danoInimigo);
                }
                if (!jogador.estaVivo()) {
                    System.out.println("\nVocê foi derrotado por " + inimigo.getNome() + ". Fim de jogo.");
                    return false;
                }
                System.out.println("=========================================\n");
                return true;
            }

            if (danoInimigo > 0) {
                if (danoInimigo >= inimigo.getAtaqueBase() * 2) {
                    System.out.println(inimigo.getNome() + " usou seu ataque especial.");
                } else {
                    System.out.println(inimigo.getNome() + " ataca você.");
                }
                aplicarDanoAoJogador(jogador, inimigo, danoInimigo);
            } else if (inimigo.getVidaAtual() > vidaInimigoAntes) {
                int curou = inimigo.getVidaAtual() - vidaInimigoAntes;
                System.out.println(inimigo.getNome() + " recuperou " + curou + " pontos de vida.");
            } else {
                System.out.println(inimigo.getNome() + " não causou dano neste turno.");
            }

            if (jogador instanceof Guerreiro) {
                ((Guerreiro) jogador).finalizarRodada();
            }

            rodada++;
        }

        if (!jogador.estaVivo()) {
            System.out.println("\nVocê foi derrotado por " + inimigo.getNome() + ". Fim de jogo.");
            return false;
        }

        System.out.println("=========================================\n");
        return true;
    }

    private static void aplicarDanoAoJogador(Personagem jogador, Inimigo inimigo, int danoBruto) {
        int danoEfetivo = Math.max(1, danoBruto - jogador.getDefesa());
        jogador.receberDano(danoEfetivo);
        System.out.println(inimigo.getNome() + " causou " + danoEfetivo + " de dano. (Sua defesa absorveu " + jogador.getDefesa() + ")");
    }

    private static void executarAcaoJogador(Personagem jogador, InimigoCombatenteAdapter alvo, int opcao) {
        if (jogador instanceof Guerreiro) {
            Guerreiro guerreiro = (Guerreiro) jogador;
            switch (opcao) {
                case 1:
                    System.out.println("\nVocê avança com sua espada.");
                    jogador.ataqueBasico(alvo);
                    break;
                case 2:
                    if (!guerreiro.executarGolpePesadoSeCarregado(alvo)) {
                        guerreiro.prepararGolpePesado();
                        System.out.println("\nVocê prepara seu golpe pesado para o próximo turno.");
                    } else {
                        System.out.println("\nGolpe pesado acertou em cheio.");
                    }
                    break;
                case 3:
                    guerreiro.Aumento();
                    System.out.println("\nVocê ergue seu escudo (+3 de defesa ativado pelas próximas 4 rodadas).");
                    break;
            }
        } else if (jogador instanceof Mago) {
            Mago mago = (Mago) jogador;
            switch (opcao) {
                case 1:
                    System.out.println("\nVocê golpeia com seu cajado.");
                    jogador.ataqueBasico(alvo);
                    break;
                case 2:
                    if (mago.getManaAtual() >= 20) {
                        System.out.println("\nVocê conjura uma bola de fogo.");
                        mago.bolaDeFogo(alvo);
                    } else {
                        System.out.println("\nMana insuficiente (" + mago.getManaAtual() + "/20). Você perdeu o turno.");
                    }
                    break;
                case 3:
                    mago.recuperarMana();
                    System.out.println("\nVocê canalizou energia e recuperou 10 de mana (mana atual: " + mago.getManaAtual() + "/" + mago.getManaMaxima() + ").");
                    break;
            }
        }
    }

    public static String lerLinha() {
        if (!scanner.hasNextLine()) {
            return "";
        }
        return scanner.nextLine().trim();
    }

    public static int lerOpcao(int min, int max) {
        int opcao = min;
        while (true) {
            if (!scanner.hasNextLine()) {
                return min;
            }
            String entrada = scanner.nextLine().trim();
            try {
                opcao = Integer.parseInt(entrada);
                if (opcao >= min && opcao <= max) {
                    return opcao;
                }
            } catch (NumberFormatException ignored) {}
            System.out.print("Opção inválida. Digite um número entre " + min + " e " + max + ": ");
        }
    }
}
