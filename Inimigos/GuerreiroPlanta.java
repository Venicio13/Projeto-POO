package Inimigos;
public class GuerreiroPlanta extends Inimigo{
    
    
    
    
    //guerreiro planta generico
    public GuerreiroPlanta(){
        super("Guerreiro Planta", 80, 10, 0, 4);
        maxCuras = 2;
    }
    
    //ele se cura

    @Override 
    public void cura(){
        recuperaVida(20);
    }


    @Override 
    public int ataqueEspecial(){
        return ataqueBase * 2; // colocar + defesa do personagem e tirar o x2 quando juntar tudo
    }
    
}