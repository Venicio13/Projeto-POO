package Inimigos;

public class Goblin extends Inimigo{

    //goblin generico
    public Goblin() {
        super("Goblin", 25, 10, 2, 3);
    }

    //ataque duplo
    @Override
    public int ataqueEspecial() {
        return ataqueBase * 2;
    }
}
