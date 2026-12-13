package util;

import java.util.Random;

public final class Sorteio {
    private static final Random sorte = new Random();
    private static final Random rota = new Random();

    private Sorteio() {}

    public static void definirSemente(long semente) {
        sorte.setSeed(semente);
        rota.setSeed(semente);
    }

    public static double probabilidade() {
        return sorte.nextDouble();
    }

    public static int indice(int tamanho) {
        return rota.nextInt(tamanho);
    }
}
