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
        if (sorteio < 0.35) {
            int dano = 12;
            jogador.receberDano(dano);
            System.out.println("\nO baú estava protegido por uma armadilha de dardos.");
            System.out.println("Você perdeu " + dano + " pontos de vida. Vida atual: "
                    + Math.max(0, jogador.getVidaAtual()) + "/" + jogador.getVidaMaxima());
        } else if (sorteio < 0.70) {
            jogador.setAtaque(jogador.getAtaque() + 2);
            System.out.println("\nVocê encontrou uma lâmina encantada dentro do baú.");
            System.out.println("Seu ataque aumentou em +2. Ataque atual: " + jogador.getAtaque());
        } else {
            jogador.setDefesa(jogador.getDefesa() + 2);
            System.out.println("\nVocê encontrou um amuleto protetor dentro do baú.");
            System.out.println("Sua defesa aumentou em +2. Defesa atual: " + jogador.getDefesa());
        }
        System.out.println("=========================================");
    }
}
