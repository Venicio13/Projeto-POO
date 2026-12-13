package personagens;

import itens.PocaoVida;

public final class Arqueiro extends Personagem {
    private static final int FOCO_MAXIMO = 2;
    private int foco;

    public Arqueiro(String nome, int vidaAtual, int vidaMaxima, int ataque, int defesa) {
        super(nome, vidaAtual, vidaMaxima, ataque, defesa);
    }

    public Arqueiro(String nome) {
        this(nome, 100, 100, 19, 8);
        getInventario().adicionarItem(new PocaoVida(), 2);
    }

    public int getFoco() {
        return foco;
    }

    @Override
    public void ataqueBasico(Combatente alvo) {
        super.ataqueBasico(alvo);
        foco = Math.min(foco + 1, FOCO_MAXIMO);
    }

    public void tiroPreciso(Combatente alvo) {
        if (foco < FOCO_MAXIMO) {
            throw new IllegalStateException("Foco insuficiente para usar Tiro Preciso!");
        }

        int dano = Math.max(0, getAtaque() * 2 - alvo.getDefesa());
        alvo.receberDano(dano);
        foco = 0;
    }
}
