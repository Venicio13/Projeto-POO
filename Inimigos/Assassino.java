package Inimigos;

public class Assassino extends Inimigo{

    private int ataqueMaximo;   // teto do ataque, para o buff não crescer sem limite

    //assassino generico: ataque alto, vida baixa, sem cura
    public Assassino(){
        super("Assassino", 35, 25, 1, 4);
        ataqueMaximo = ataqueBase * 2;
    }

    //especial sem dano que aumenta o próprio ataque em 5 tem teto
    @Override
public int ataqueEspecial(){
    if(ataqueBase >= ataqueMaximo){
        return atacar();   // já no teto ele ataca em vez de desperdiçar o turno
    }
    ataqueBase = Math.min(ataqueMaximo, ataqueBase + 5);
    return 0;
}
}
