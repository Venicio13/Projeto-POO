package eventos;

import personagens.Personagem;
import personagens.Combatente;
import personagens.Mago;
import personagens.Guerreiro;
import Inimigos.Inimigo;
import personagens.Arqueiro;
import util.Entrada;
import java.util.function.Supplier;

public class EventoBatalha implements Evento {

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
            System.out.println("\nRodada " + rodada + " | Vida: " + jogador.getVidaAtual()
                    + "/" + jogador.getVidaMaxima() + " | Defesa: " + jogador.getDefesa());
            System.out.println(inimigo.getNome() + " | Vida: " + alvo.getVidaAtual()
                    + " | Defesa: " + alvo.getDefesa());
            int antes = alvo.getVidaAtual();
            if (jogador instanceof Guerreiro guerreiro && guerreiro.executarGolpePesadoSeCarregado(alvo)) {
                System.out.println("Golpe pesado liberado!");
            } else {
                escolherAcao(jogador, alvo);
            }
            if (alvo.getVidaAtual() < antes) {
                System.out.println("Você causou " + (antes - alvo.getVidaAtual()) + " de dano.");
            }
            if (alvo.estaVivo()) {
                int vidaAntes = alvo.getVidaAtual();
                int ataque = inimigo.agir();
                if (ataque > 0) {
                    int dano = Math.max(1, ataque - jogador.getDefesa());
                    jogador.receberDano(dano);
                    System.out.println(inimigo.getNome() + " causou " + dano + " de dano.");
                } else if (alvo.getVidaAtual() > vidaAntes) {
                    System.out.println(inimigo.getNome() + " se curou.");
                } else {
                    System.out.println(inimigo.getNome() + " não causou dano.");
                }
            }
            if (jogador instanceof Guerreiro guerreiro) {
                guerreiro.finalizarRodada();
            } else if (jogador instanceof Mago mago) {
                mago.recuperarMana();
            }
            rodada++;
        }
        if (jogador instanceof Guerreiro guerreiro) {
            guerreiro.encerrarCombate();
        }
        System.out.println(jogador.estaVivo() ? "Você venceu a batalha!" : "Derrota contra " + inimigo.getNome());
        return jogador.estaVivo();
    }

    private static void escolherAcao(Personagem jogador, Combatente alvo) {
        while (true) {
            System.out.println("1 - Ataque básico");
            if (jogador instanceof Guerreiro) {
                System.out.println("2 - Golpe pesado (3x ataque no próximo turno)   3 - Defesa +3 por 3 rodadas");
            } else if (jogador instanceof Mago mago) {
                System.out.println("Mana: " + mago.getManaAtual() + " | 2 - Bola de fogo (20 de mana)   3 - Meditar (+10 de mana extra)");
            } else if (jogador instanceof Arqueiro arqueiro) {
                System.out.println("Foco: " + arqueiro.getFoco() + "/2 | 2 - Tiro preciso (2 de foco) | Ataque básico dá +1 de foco");
            }
            int opcaoItem = jogador instanceof Arqueiro ? 3 : 4;
            System.out.println(opcaoItem + " - Usar item");
            int opcao = Entrada.lerOpcao(1, opcaoItem);
            if (opcao == opcaoItem) {
                if (jogador.getInventario().abrirMenu(jogador)) {
                    return;
                }
                continue;
            }
            if (opcao == 1) {
                jogador.ataqueBasico(alvo);
            } else if (jogador instanceof Guerreiro guerreiro) {
                if (opcao == 2) {
                    guerreiro.prepararGolpePesado();
                    System.out.println("Preparando o golpe pesado...");
                } else {
                    guerreiro.Aumento();
                }
            } else if (jogador instanceof Mago mago) {
                if (opcao == 3) {
                    mago.recuperarMana();
                } else if (mago.getManaAtual() >= 20) {
                    mago.bolaDeFogo(alvo);
                } else {
                    System.out.println("Mana insuficiente.");
                    continue;
                }
            } else if (jogador instanceof Arqueiro arqueiro) {
                if (arqueiro.getFoco() < 2) {
                    System.out.println("O tiro preciso exige 2 de foco. Escolha outra ação.");
                    continue;
                }
                arqueiro.tiroPreciso(alvo);
            }
            return;
        }
    }
}
