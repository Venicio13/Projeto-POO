package Inimigos;
public abstract class Inimigo{
    
    private String nome;
    private int vidaMax;
    protected int vidaAtual;
    protected int ataqueBase;
    protected int defesaBase;
    protected int intervaloEspecial;
    protected int contadorEspecial;
    protected int maxCuras = 0;
    protected int curasUsadas = 0;
    
    //construtor
    
    public Inimigo(String nome, int vidaMax, int ataqueBase, int defesaBase, int intervaloEspecial){
        this.nome = nome;
        this.vidaMax = vidaMax;
        this.vidaAtual = vidaMax;
        this.ataqueBase = ataqueBase;
        this.defesaBase = defesaBase;
        this.intervaloEspecial = intervaloEspecial;
        this.contadorEspecial = 0;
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
 //########################################################################################//

    public int atacar(){
        return Math.max(1, ((int)((1 + (Math.random() * 0.4 - 0.2)) * ataqueBase)));
    }
    
    public void recebeDano(int dano){
       if(estaVivo() && dano > 0){
        vidaAtual = Math.max(0, vidaAtual - Math.max(1, (dano - defesaBase))); 
       }
    }
    
    public final boolean estaVivo(){
        return (vidaAtual > 0);
    }


    //método Agir que devolve o dano causado no turno, ou 0 se curou ou morreu
    public int agir(){
    if(!estaVivo()){
        return 0;
    }

    contadorEspecial++;

            // 1. especial pronto
    if(contadorEspecial >= intervaloEspecial){
        contadorEspecial = 0;
        return ataqueEspecial();
    }

            // 2. pode curar e vida abaixo de 30%
    if(podeCurar() && vidaAtual * 10 < vidaMax * 3){
        cura();
        curasUsadas++;
        return 0;
    }

            // 3. ataque normal
    return atacar();
    }
    
    //métodos sobre cura não são abstratos, pois nem todos curam
    //OBS: ajustar maxCuras para os inimigos que podem curar, e curasUsadas para 0 no construtor
    
    public void cura(){}
    
    protected final boolean podeCurar(){
        return (curasUsadas < maxCuras);
    }
    
    protected void recuperaVida(int quantidade){
        if(estaVivo()){
            vidaAtual = Math.min(vidaMax, vidaAtual + quantidade);
        }
    }
}