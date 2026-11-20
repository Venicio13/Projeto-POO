package Inimigos;
public abstract class Inimigo{
    
    private String nome;
    private int vidaMax;
    protected int vidaAtual;
    protected int ataqueBase;
    protected int defesaBase;
    
    //construtor
    
    public Inimigo(String nome, int vidaMax, int ataqueBase, int defesaBase){
        this.nome = nome;
        this.vidaMax = vidaMax;
        this.vidaAtual = vidaMax;
        this.ataqueBase = ataqueBase;
        this.defesaBase = defesaBase;
    }
    
    //getters
    
    public String getNome() {
        return nome;
    }
    
    public int getVidaMax() {
        return vidaMax;
    }
    
    public int getVidaAtual() {
        return vidaAtual;
    }
    
    public int getAtaqueBase() {
        return ataqueBase;
    }
    
    public int getDefesaBase() {
        return defesaBase;
    }
    
    //métodos abstratos
    
    public abstract int ataqueEspecial();
    
    //métodos concretos

    public int atacar(){
        return Math.max(1, ((int)((1 + (Math.random() * 0.4 - 0.2)) * ataqueBase)));
    }
    
    public void recebeDano(int dano){
       if(estaVivo()){
           vidaAtual = Math.max(0, vidaAtual - Math.max(1, (dano - defesaBase))); 
       }
    }
    
    public final boolean estaVivo(){
        return (vidaAtual > 0);
    }
    
    //métodos sobre cura não são abstratos, pois nem todos curam
    //OBS: @override no "cura" (fazer o inimigo curável) 
    //deve ser seguido por um @override no (podeCurar) para tornar True
    
    public void cura(){}
    
    public boolean podeCurar(){
        return false;
    }
    
    protected void recuperaVida(int quantidade){
        if(estaVivo()){
            vidaAtual = Math.min(vidaMax, vidaAtual + quantidade);
        }
    }
}