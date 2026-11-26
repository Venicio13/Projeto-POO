package Inimigos;

public class Troll extends Inimigo{
    

    //troll generico
    public Troll(){
        super("Troll", 100, 20, 5, 4);
    }

   //ataque duplo
   @Override 
   public int ataqueEspecial() {
        return ataqueBase * 2;
    }
    
}
