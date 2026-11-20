package Inimigos;
public class MainTeste {
    public static void main(String[] args) {
        
        Troll nicolas = new Troll();
        
        System.out.println(nicolas.getVidaAtual());
        
        nicolas.recebeDano(10);
        
        System.out.println(nicolas.getVidaAtual());
    }
}
