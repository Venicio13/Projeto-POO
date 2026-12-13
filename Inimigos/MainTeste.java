package Inimigos;

public class MainTeste {
    public static void main(String[] args) {
        Inimigo p = new PortaInferno();

        for(int i = 1; i <= 5; i++){
            System.out.println("Turno " + i + ": " + p.agir() + " | vida " + p.getVidaAtual());
        }

        p.recebeDano(16);   // dano efetivo 10 -> vida 56
        System.out.println("Apos dano 16: vida " + p.getVidaAtual());

        p.recebeDano(3);    // 3 - 6 é negativo, vale o dano mínimo 1 -> vida 55
        System.out.println("Apos dano 3: vida " + p.getVidaAtual());

        p.recebeDano(999);
        System.out.println("Apos 999: vida " + p.getVidaAtual() + " | vivo? " + p.estaVivo());
        System.out.println("Morta agir(): " + p.agir());
    }
}
