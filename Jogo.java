import personagens.Personagem;
import personagens.Mago;
import personagens.Guerreiro;
import util.Entrada;
import eventos.Evento;
import eventos.EventoBatalha;
import eventos.EventoAltar;
import eventos.EventoAcampamento;
import eventos.EventoCura;
import eventos.EventoForja;
import eventos.EventoBau;
import eventos.EventoBoss;
import eventos.TabelaEventos;
import personagens.Arqueiro;
import Inimigos.Acolito;
import Inimigos.Assassino;
import Inimigos.Bombastico;
import Inimigos.Goblin;
import Inimigos.Golem;
import Inimigos.GuerreiroPlanta;
import Inimigos.Lunatico;
import Inimigos.Troll;


public class Jogo {

    private Personagem jogador;
    private final TabelaEventos tabelaEventos;

    public Jogo() {
        this.tabelaEventos = new TabelaEventos();
    }

    public void carregarEventosPadrao() {
        if (!tabelaEventos.estaVazia()) {
            return;
        }
        // Eventos de batalha genérica
        tabelaEventos.adicionarEvento(new EventoBatalha(Goblin::new, "Um goblin usa uma das correntes como coleira para arrastar a mula da caravana."));
        tabelaEventos.adicionarEvento(new EventoBatalha(Troll::new, "O troll enrolou a corrente na ponte. A cada puxão, mais uma tábua cai no rio."));
        tabelaEventos.adicionarEvento(new EventoBatalha(Acolito::new, "Um acólito canta junto ao poço. A corrente vibra e a névoa sobe pela borda."));
        tabelaEventos.adicionarEvento(new EventoBatalha(Assassino::new, "Você ouve uma imitação do assobio de Lia. Um elo tilinta e denuncia o assassino."));
        tabelaEventos.adicionarEvento(new EventoBatalha(Bombastico::new, "O Bombástico acende o pavio junto ao carro de mantimentos. A corrente prende o carro ao chão."));
        tabelaEventos.adicionarEvento(new EventoBatalha(Golem::new, "O marco de pedra que indica o caminho da vila se levanta. Há uma corrente cravada no peito do golem."));
        tabelaEventos.adicionarEvento(new EventoBatalha(GuerreiroPlanta::new, "As raízes de um guerreiro planta apertam a corrente. Nos galhos, você vê o lenço azul de Lia."));
        tabelaEventos.adicionarEvento(new EventoBatalha(Lunatico::new, "O lunático bate a corrente contra os trilhos da mina. O barulho encobre os gritos de socorro."));

        // Eventos de escolha
        tabelaEventos.adicionarEvento(new EventoBau());
        tabelaEventos.adicionarEvento(new EventoAltar());

        // Eventos de suporte
        tabelaEventos.adicionarEvento(new EventoCura());
        tabelaEventos.adicionarEvento(new EventoForja());
        tabelaEventos.adicionarEvento(new EventoAcampamento());

        // Evento chefe
        tabelaEventos.adicionarEvento(new EventoBoss());
    }

    public void iniciar() {
        System.out.println("=========================================");
        System.out.println("           O Sino de Valebruma           ");
        System.out.println("=========================================");

        System.out.print("Digite o nome do seu herói: ");
        String nome = Entrada.lerLinha();
        if (nome.isEmpty()) {
            nome = "Herói";
        }

        System.out.println("\nEscolha a sua classe:");
        System.out.println("1 - Guerreiro | Golpe pesado e postura defensiva");
        System.out.println("2 - Mago | Bola de fogo e meditação");
        System.out.println("3 - Arqueiro | Ataques básicos acumulam foco para o tiro preciso");
        jogador = switch (Entrada.lerOpcao(1, 3)) {
            case 1 -> new Guerreiro(nome);
            case 2 -> new Mago(nome);
            default -> new Arqueiro(nome);
        };
        System.out.println("\nToda noite, o sino de Valebruma guia os viajantes pela neblina.");
        System.out.println("Hoje, quando a caravana das crianças cruzava o bosque, o sino se calou.");
        System.out.println("Baphomet arrastou a torre para o outro lado da Porta do Inferno.");
        System.out.println("Oito correntes prendem o sino. Cada uma está nas mãos de um guardião.");
        System.out.println("Da mata vem um assobio: duas notas curtas e uma longa.");
        System.out.println("É o sinal que você ensinou à sua irmã Lia quando ela era pequena.");
        System.out.println("— Aguenta firme, Lia. Vou tocar esse sino.");
        exibirStatus();
        carregarEventosPadrao();
        loopExploracao();
    }

    private void loopExploracao() {
        int correntesPartidas = 0;
        int total = tabelaEventos.getQuantidadeEventos();
        while (jogador.estaVivo() && !tabelaEventos.estaVazia()) {
            int etapa = total - tabelaEventos.getQuantidadeEventos() + 1;
            System.out.println("\nEtapa " + etapa + "/" + total + " | Vida: " + jogador.getVidaAtual());
            System.out.println("1 - Explorar   2 - Ver status   3 - Inventário   4 - Sair");
            int escolha = Entrada.lerOpcao(1, 4);
            if (escolha == 4) {
                return;
            }
            if (escolha == 2) {
                exibirStatus();
                continue;
            }
            if (escolha == 3) {
                jogador.getInventario().abrirMenu(jogador);
                continue;
            }
            Evento evento = tabelaEventos.sortearEvento();
            evento.executar(jogador);
            if (jogador.estaVivo() && evento instanceof EventoBatalha) {
                correntesPartidas++;
                System.out.println("A corrente se parte. (" + correntesPartidas + "/8)");
                if (correntesPartidas == 4) {
                    System.out.println("Por uma fresta na névoa, você vê pequenas lanternas formando um círculo.");
                    System.out.println("Lia reuniu as crianças. Elas esperam o sinal para voltar.");
                } else if (correntesPartidas == 8) {
                    System.out.println("O último elo cai. Agora você consegue ver a estrada até a Porta do Inferno.");
                }
                int cura = Math.min(20, jogador.getVidaMaxima() - jogador.getVidaAtual());
                jogador.setVidaAtual(jogador.getVidaAtual() + cura);
                System.out.println("Após a batalha você recuperou " + cura + " de vida.");
            }
        }
        if (jogador.estaVivo()) {
            System.out.println("\nVocê puxa a corda. Duas badaladas curtas e uma longa.");
            System.out.println("Uma a uma, as lanternas saem da névoa. Lia vem por último, contando as crianças.");
            System.out.println("— Estão todas aqui, " + jogador.getNome() + ". Agora vamos pra casa.");
        } else {
            System.out.println("\nSua lanterna cai. Ao longe, Lia assobia até ouvir uma resposta.");
            System.out.println("Na vila, outra pessoa acende uma tocha e segue a trilha que você abriu.");
        }
        System.out.println(jogador.estaVivo() ? "Vitória! Você concluiu a campanha." : "Fim de jogo. Você foi derrotado.");
        exibirStatus();
    }

    public void exibirStatus() {
        if (jogador == null) {
            System.out.println("Nenhum personagem criado ainda.");
            return;
        }

        System.out.println("-----------------------------------------");
        System.out.println("Status do personagem:");
        System.out.println("Nome: " + jogador.getNome());
        System.out.println("Classe: " + jogador.getClass().getSimpleName());
        System.out.println("Vida: " + jogador.getVidaAtual() + "/" + jogador.getVidaMaxima());
        System.out.println("Ataque: " + jogador.getAtaque());
        System.out.println("Defesa: " + jogador.getDefesa());
        if (jogador instanceof Arqueiro arqueiro) {
            System.out.println("Foco: " + arqueiro.getFoco() + "/2");
        }
        if (jogador instanceof Mago) {
            Mago m = (Mago) jogador;
            System.out.println("Mana: " + m.getManaAtual() + "/" + m.getManaMaxima());
        }
        System.out.println("-----------------------------------------");
    }

    public Personagem getJogador() {
        return jogador;
    }

    public void setJogador(Personagem jogador) {
        this.jogador = jogador;
    }

    public TabelaEventos getTabelaEventos() {
        return tabelaEventos;
    }
}
