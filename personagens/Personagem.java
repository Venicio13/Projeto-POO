package personagens;

import itens.Inventario;

public abstract class Personagem implements Combatente{

    private String nome;
    private int vidaAtual;
    private final int vidaMaxima;
    private int defesa;
    private int ataque;
    private final Inventario inventario;

    public Personagem(String nome, int vidaAtual, int vidaMaxima, int ataque, int defesa){
        this.nome = nome;
        this.vidaAtual = vidaAtual;
        this.vidaMaxima = vidaMaxima;
        this.ataque = ataque;
        this.defesa = defesa;
        this.inventario = new Inventario();
    }

    public final Inventario getInventario() {
        return inventario;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    @Override
    public int getVidaAtual() {
        return vidaAtual;
    }

    public void setVidaAtual(int vidaAtual) {
        this.vidaAtual = vidaAtual;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    @Override
    public int getDefesa() {
        return defesa;
    }

    public void melhorarDefesa(int bonus) {
        defesa += bonus;
    }

    public void setDefesa(int defesa) {
        this.defesa = defesa;
    }

    public int getAtaque() {
        return ataque;
    }

    public void setAtaque(int ataque) {
        this.ataque = ataque;
    }
    @Override
    public void ataqueBasico(Combatente alvo){
        int dano = Math.max(0, getAtaque() - alvo.getDefesa());
        alvo.receberDano(dano);
    }
    @Override
    public void receberDano(int danoBruto){
        setVidaAtual(Math.max(0, getVidaAtual() - Math.max(0, danoBruto)));
    }

    @Override
    public boolean estaVivo (){
        return getVidaAtual() > 0;
    }

}
