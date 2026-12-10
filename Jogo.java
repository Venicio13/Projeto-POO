import Inimigos.Acolito;
import Inimigos.Assassino;
import Inimigos.Bombastico;
import Inimigos.Goblin;
import Inimigos.Golem;
import Inimigos.GuerreiroPlanta;
import Inimigos.Lunatico;
import Inimigos.Troll;
import java.util.Scanner;

public class Jogo {

    private Personagem jogador;
    private final TabelaEventos tabelaEventos;

    public Jogo() {
        this.tabelaEventos = new TabelaEventos();
    }

    public void carregarEventosPadrao() {
        // Eventos de batalha genérica
        tabelaEventos.adicionarEvento(new EventoBatalha(Goblin::new, "Um goblin salta da floresta com uma adaga."));
        tabelaEventos.adicionarEvento(new EventoBatalha(Troll::new, "Um troll enorme bloqueia a passagem com um porrete."));
        tabelaEventos.adicionarEvento(new EventoBatalha(Acolito::new, "Um acólito sombrio aparece entoando um cântico."));
        tabelaEventos.adicionarEvento(new EventoBatalha(Assassino::new, "Um assassino surge das sombras preparado para atacar."));
        tabelaEventos.adicionarEvento(new EventoBatalha(Bombastico::new, "Um bombástico instável se aproxima soltando faíscas."));
        tabelaEventos.adicionarEvento(new EventoBatalha(Golem::new, "Um golem de pedra desperta e bloqueia a trilha."));
        tabelaEventos.adicionarEvento(new EventoBatalha(GuerreiroPlanta::new, "Um guerreiro planta emerge da vegetação."));
        tabelaEventos.adicionarEvento(new EventoBatalha(Lunatico::new, "Um lunático avança descontrolado em sua direção."));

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
        System.out.println("           Bem-vindo ao jogo             ");
        System.out.println("=========================================");

        System.out.print("Digite o nome do seu herói: ");
        String nome = EventoBatalha.lerLinha();
        if (nome.isEmpty()) {
            nome = "Herói";
        }

        System.out.println("\nEscolha a sua classe:");
        System.out.println("1 - Guerreiro (Vida: 100 | Ataque: 15 | Defesa: 10 | Habilidades: Golpe Pesado e Postura Defensiva)");
        System.out.println("2 - Mago      (Vida: 80  | Ataque: 18 | Defesa: 5  | Habilidades: Bola de Fogo e Recuperar Mana)");
        System.out.print("Digite a opção desejada (1 ou 2): ");

        int opcao = EventoBatalha.lerOpcao(1, 2);

        if (opcao == 1) {
            jogador = new Guerreiro(nome);
            System.out.println("\nVocê escolheu a classe Guerreiro para " + jogador.getNome() + ".");
        } else {
            jogador = new Mago(nome);
            System.out.println("\nVocê escolheu a classe Mago para " + jogador.getNome() + ".");
        }

        exibirStatus();

        carregarEventosPadrao();
        System.out.println("\nTabela de eventos carregada com " + tabelaEventos.getQuantidadeEventos() + " eventos.");

        loopExploracao();
    }

    public void iniciar(Scanner scanner) {
        iniciar();
    }

    private void loopExploracao() {
        while (jogador.estaVivo()) {
            System.out.println("\nO que você deseja fazer?");
            System.out.println("1 - Explorar (sortear próximo evento)");
            System.out.println("2 - Ver status do personagem");
            System.out.println("3 - Abrir inventário");
            System.out.println("4 - Sair do jogo");
            System.out.print("Sua escolha: ");

            int escolha = EventoBatalha.lerOpcao(1, 4);

            if (escolha == 1) {
                Evento evento = tabelaEventos.sortearEvento();
                if (evento != null) {
                    evento.executar(jogador);
                } else {
                    System.out.println("Nenhum evento disponível na tabela.");
                }
            } else if (escolha == 2) {
                exibirStatus();
            } else if (escolha == 3) {
                jogador.getInventario().abrirMenu(jogador);
            } else {
                System.out.println("\nObrigado por jogar. Até a próxima jornada.");
                break;
            }
        }

        if (!jogador.estaVivo()) {
            System.out.println("\nFim de jogo: seu personagem foi derrotado.");
        }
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
