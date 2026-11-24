package Inimigos;
public class MainTeste {
    public static void main(String[] args) {
        
        Inimigo t = new Troll();

        Inimigo g = new Goblin();

        System.out.println(g.getVidaAtual());

        g.recebeDano(t.atacar());

        System.out.println(g.getVidaAtual());

        g.cura();

        System.out.println(g.getVidaAtual());

    }
}
