public class EventoBau implements Evento {

    @Override
    public void executar(Personagem jogador) {
        System.out.println("\n=========================================");
        System.out.println("Evento: Baú misterioso");
        System.out.println("=========================================");
        System.out.println("Você encontra um baú antigo parcialmente coberto por raízes.");
        System.out.println("1 - Abrir o baú");
        System.out.println("2 - Ignorar e seguir em frente");
        System.out.print("Sua escolha (1 ou 2): ");

        int escolha = EventoBatalha.lerOpcao(1, 2);
        if (escolha == 2) {
            System.out.println("\nVocê decide não arriscar e continua seu caminho.");
            System.out.println("=========================================");
            return;
        }

        double sorteio = Math.random();
        if (sorteio < 0.25) {
            int dano = 12;
            jogador.receberDano(dano);
            System.out.println("\nO baú estava protegido por uma armadilha de dardos.");
            System.out.println("Você perdeu " + dano + " pontos de vida. Vida atual: "
                    + Math.max(0, jogador.getVidaAtual()) + "/" + jogador.getVidaMaxima());
        } else if (sorteio < 0.50) {
            Item item = new PocaoVida();
            jogador.getInventario().adicionarItem(item);
            System.out.println("\nVocê encontrou: " + item.getNome() + " (guardado no inventário).");
        } else if (sorteio < 0.70) {
            Item item = new PocaoMana();
            jogador.getInventario().adicionarItem(item);
            System.out.println("\nVocê encontrou: " + item.getNome() + " (guardado no inventário).");
        } else if (sorteio < 0.85) {
            Item item = new ElixirForca();
            jogador.getInventario().adicionarItem(item);
            System.out.println("\nVocê encontrou: " + item.getNome() + " (guardado no inventário).");
        } else {
            Item item = new ElixirDefesa();
            jogador.getInventario().adicionarItem(item);
            System.out.println("\nVocê encontrou: " + item.getNome() + " (guardado no inventário).");
        }
        System.out.println("=========================================");
    }
}
