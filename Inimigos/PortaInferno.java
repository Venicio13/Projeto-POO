package Inimigos;

public class PortaInferno extends Inimigo{

    //porta (tem que levar ao baphomet logo depois)
    public PortaInferno(){
        super("Porta do Inferno", 66, 0, 6, 99);
    }

    //nunca ataca
    @Override
    public int atacar(){
        return 0;
    }

    //não faz nada, e nunca acontece
    @Override
    public int ataqueEspecial(){
        return 0;
    }
}
