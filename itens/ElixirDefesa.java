package itens;

import personagens.Personagem;

public class ElixirDefesa extends Item {

    private final int bonusDefesa;

    public ElixirDefesa() {
        this(2);
    }

    public ElixirDefesa(int bonusDefesa) {
        super("Elixir de Defesa", "Aumenta a defesa em +" + bonusDefesa + " permanentemente.");
        this.bonusDefesa = bonusDefesa;
    }

    @Override
    public boolean usar(Personagem jogador) {
        jogador.melhorarDefesa(bonusDefesa);
        System.out.println("Você usou o Elixir de Defesa. Defesa aumentou em +" + bonusDefesa
                + ". (Defesa atual: " + jogador.getDefesa() + ")");
        return true;
    }
}
