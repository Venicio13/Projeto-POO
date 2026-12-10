public class EventoCura implements Evento {

    private final int quantidadeCura;

    public EventoCura() {
        this(35);
    }

    public EventoCura(int quantidadeCura) {
        this.quantidadeCura = quantidadeCura;
    }

    @Override
    public void executar(Personagem jogador) {
        System.out.println("\n=========================================");
        System.out.println("Evento: Fonte de cura");
        System.out.println("=========================================");
        System.out.println("Você encontra um santuário pacífico escondido no bosque, onde Nicolas von habita.");
        System.out.println("Ao descansar e beber da água límpida de von, suas feridas começam a cicatrizar.");

        int vidaAntes = jogador.getVidaAtual();
        int novaVida = Math.min(jogador.getVidaMaxima(), vidaAntes + quantidadeCura);
        jogador.setVidaAtual(novaVida);
        int curou = novaVida - vidaAntes;

        System.out.println("\nVocê recuperou " + curou + " pontos de vida.");
        System.out.println("Vida atual: " + jogador.getVidaAtual() + "/" + jogador.getVidaMaxima());

        if (jogador instanceof Mago) {
            Mago mago = (Mago) jogador;
            int manaAntes = mago.getManaAtual();
            mago.recuperarMana();
            mago.recuperarMana(); // 2 pra Recupera 20 de mana
            int manaRecuperada = mago.getManaAtual() - manaAntes;
            System.out.println("A energia mística de Nick restaurou " + manaRecuperada + " pontos de mana.");
            System.out.println("Mana atual: " + mago.getManaAtual() + "/" + mago.getManaMaxima());
        }

        System.out.println("=========================================");
    }
}
