package Inimigos;

public class MainTeste {
    public static void main(String[] args) {

        Inimigo g = new Goblin();
mostra("Inicial", g, -1);

g.recebeDano(20);   // dano efetivo 17 -> vida 8 (abaixo de 30% de 25 = 7,5? ver nota)
mostra("Apos dano 20", g, -1);

mostra("Turno 1", g, g.agir());   // ataca, nao cura
mostra("Turno 2", g, g.agir());   // ataca, nao cura
mostra("Turno 3", g, g.agir());   // especial (20)
mostra("Turno 4", g, g.agir());   // ataca

    }

    // retorno -1 significa "nao chamou agir, so mostrando o estado"
    private static void mostra(String rotulo, Inimigo e, int retorno) {
        String saida = (retorno >= 0) ? " | agir() devolveu " + retorno : "";
        System.out.println(rotulo + ": vida " + e.getVidaAtual() + "/" + e.getVidaMax()
                + " | curas usadas " + e.curasUsadas
                + " | vivo? " + e.estaVivo() + saida);
    }
}