package Inimigos;

public class Acolito extends Inimigo{
    

    //acolito generico
    public Acolito(){
        super("Acólito", 40, 20, 0, 2);
    }
    
    //ataque de cura
    @Override 
    public int ataqueEspecial() {
        recuperaVida((int)Math.ceil(ataqueBase/2.0));   
        return ataqueBase;                //colocar + defesa do personagem quando juntar
    }
    
}
