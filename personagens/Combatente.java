package personagens;

public interface Combatente {

    void ataqueBasico(Combatente alvo);
    void receberDano(int danoBruto);
    boolean estaVivo();
    int getDefesa();
    int getVidaAtual();
}
