package itens;

import personagens.Personagem;

public class PocaoVida extends Item {

    private final int cura;

    public PocaoVida() {
        this(30);
    }

    public PocaoVida(int cura) {
        super("Poção de Vida", "Recupera até " + cura + " pontos de vida.");
        this.cura = cura;
    }

    @Override
    public boolean usar(Personagem jogador) {
        if (jogador.getVidaAtual() >= jogador.getVidaMaxima()) {
            System.out.println("Sua vida já está no máximo.");
            return false;
        }

        int vidaAntes = jogador.getVidaAtual();
        int novaVida = Math.min(jogador.getVidaMaxima(), vidaAntes + cura);
        jogador.setVidaAtual(novaVida);

        System.out.println("Você bebeu a Poção de Vida e recuperou " + (novaVida - vidaAntes)
                + " pontos de vida. (Vida atual: " + jogador.getVidaAtual() + "/" + jogador.getVidaMaxima() + ")");
        return true;
    }
}
