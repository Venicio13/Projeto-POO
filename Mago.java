public class Mago extends Personagem{
    protected int manaAtual = 100;
    protected final int manaMaxima = 100;

    public Mago(String nome, int vidaAtual, int vidaMaxima, int ataque, int defesa){
        super(nome, vidaAtual, vidaMaxima, ataque, defesa);

    }

    public Mago(String nome){
        super(nome, 80, 80, 18, 5);
        getInventario().adicionarItem(new PocaoVida(), 1);
        getInventario().adicionarItem(new PocaoMana(), 2);
    }
    public int getManaMaxima() {
        return manaMaxima;
    }
    public int getManaAtual() {
        return manaAtual;
    }

    public void setManaAtual(int manaAtual) {
        this.manaAtual = manaAtual;
    }

    public void bolaDeFogo(Combatente alvo){
        if(getManaAtual() < 20){
            throw new IllegalArgumentException("Mana insuficiente para lancar Bola de Fogo!");
        }
        int dano = Math.max(0, getAtaque() + 3 - alvo.getDefesa());
        alvo.receberDano(dano);
        setManaAtual(getManaAtual() - 20);
    }
    public void recuperarMana(){
        setManaAtual(Math.min(manaAtual + 10, manaMaxima));
    }
}

