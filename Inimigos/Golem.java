package Inimigos;

public class Golem extends Inimigo{

    //golem generico
    public Golem(){
        super("Golem", 120, 8, 10, 4);
    }

    //especial dano base + 2x a própria defesa
    @Override
    public int ataqueEspecial(){
        return ataqueBase + defesaBase * 2;
    }
}
