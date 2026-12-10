public class EventoForja implements Evento {

    @Override
    public void executar(Personagem jogador) {
        System.out.println("\n=========================================");
        System.out.println("Evento: Forja abandonada");
        System.out.println("=========================================");
        System.out.println("Você encontra uma pequena forja com brasas ainda acesas.");
        System.out.println("1 - Afiar sua arma (+2 de ataque permanente)");
        System.out.println("2 - Reforçar sua armadura (+2 de defesa permanente)");
        System.out.print("Sua escolha (1 ou 2): ");

        int escolha = EventoBatalha.lerOpcao(1, 2);
        if (escolha == 1) {
            jogador.setAtaque(jogador.getAtaque() + 2);
            System.out.println("\nVocê aprimorou seu equipamento ofensivo. Ataque atual: " + jogador.getAtaque());
        } else {
            jogador.setDefesa(jogador.getDefesa() + 2);
            System.out.println("\nVocê reforçou sua proteção. Defesa atual: " + jogador.getDefesa());
        }
        System.out.println("=========================================");
    }
}
