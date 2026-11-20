package Inimigos;

public class Troll extends Inimigo{
    
    public Troll(){
        super("Troll", 100, 20, 10);
    }
    

   //ataque duplo
   @Override 
   public int ataqueEspecial() {
        return ataqueBase * 2;
    }
    
}
