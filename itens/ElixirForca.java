package itens;

import personagens.Personagem;

public class ElixirForca extends Item {

    private final int bonusAtaque;

    public ElixirForca() {
        this(2);
    }

    public ElixirForca(int bonusAtaque) {
        super("Elixir de Força", "Aumenta o ataque em +" + bonusAtaque + " permanentemente.");
        this.bonusAtaque = bonusAtaque;
    }

    @Override
    public boolean usar(Personagem jogador) {
        jogador.setAtaque(jogador.getAtaque() + bonusAtaque);
        System.out.println("Você usou o Elixir de Força. Ataque aumentou em +" + bonusAtaque
                + ". (Ataque atual: " + jogador.getAtaque() + ")");
        return true;
    }
}
