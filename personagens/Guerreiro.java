package personagens;

import itens.PocaoVida;

public final class Guerreiro extends Personagem {

    private int rodadasDeDefesaRestantes;
    private boolean golpePesadoCarregado;

    public Guerreiro(String nome, int vidaAtual, int vidaMaxima, int ataque, int defesa){
        super(nome, vidaAtual, vidaMaxima, ataque, defesa);

    }

    public Guerreiro(String nome){
        super(nome, 100, 100, 15, 7);
        getInventario().adicionarItem(new PocaoVida(), 2);
    }
    public void Aumento(){
        rodadasDeDefesaRestantes = 3;
    }
    @Override
    public int getDefesa() {
        int bonus = rodadasDeDefesaRestantes > 0 ? 3 : 0;
        return super.getDefesa() + bonus;
    }

    public void finalizarRodada() {
        if (rodadasDeDefesaRestantes > 0) {
            rodadasDeDefesaRestantes--;
        }
    }

    public void encerrarCombate() {
        golpePesadoCarregado = false;
        rodadasDeDefesaRestantes = 0;
    }

    public void prepararGolpePesado() {
        golpePesadoCarregado = true;
    }

    public boolean executarGolpePesadoSeCarregado(Combatente alvo) {
        if (!golpePesadoCarregado) {
            return false;
        }

        int dano = Math.max(0, getAtaque() * 3 - alvo.getDefesa());
        alvo.receberDano(dano);
        golpePesadoCarregado = false;
        return true;
    }

}
