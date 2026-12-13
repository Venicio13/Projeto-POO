package Inimigos;

public class Bombastico extends Inimigo{

    //bombástico generico
    public Bombastico(){
        super("Bombástico", 50, 25, 0, 6);
    }

    //nos turnos normais não faz nada (5 turnos de espera)
    @Override
    public int atacar(){
        return 0;
    }

    //6º turno: explode, causa 4x o ataque e morre
    @Override
    public int ataqueEspecial(){
        System.out.println(getNome() + " EXPLOSÃO!");
        vidaAtual = 0;
        return ataqueBase * 4;
    }
}
