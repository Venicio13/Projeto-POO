package util;

import java.util.Scanner;

public final class Entrada {
    private static final Scanner scanner = new Scanner(System.in);

    private Entrada() {}

    public static String lerLinha() {
        return scanner.nextLine().trim();
    }

    public static int lerOpcao(int min, int max) {
        int opcao = min;
        while (true) {
            String entrada = scanner.nextLine().trim();
            try {
                opcao = Integer.parseInt(entrada);
                if (opcao >= min && opcao <= max) {
                    return opcao;
                }
            } catch (NumberFormatException ignored) {}
            System.out.print("Opção inválida. Digite um número entre " + min + " e " + max + ": ");
        }
    }
}
