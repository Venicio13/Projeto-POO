package Inimigos;

public class Lunatico extends Inimigo{

    private static final int CUSTO_ESPECIAL = 10;

    //lunático generico
    public Lunatico(){
        super("Lunático", 60, 18, 0, 3);
    }

    //especial: golpe furioso, triplo do ataque, mas custa vida
    @Override
    public int ataqueEspecial(){
        vidaAtual = Math.max(1, vidaAtual - CUSTO_ESPECIAL);
        return ataqueBase * 3;
    }
}
