package Inimigos;
public class Goblin extends Inimigo{

    //goblin generico
    public Goblin() {
        super("Goblin", 30, 10, 0);
    }

    
    //ataque duplo
    @Override
    public int ataqueEspecial() {
        return ataqueBase * 2;
    }
}