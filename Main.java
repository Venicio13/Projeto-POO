import java.util.NoSuchElementException;
import util.Sorteio;

public class Main {
    public static void main(String[] args) {
        if (args.length > 0) {
            try {
                Sorteio.definirSemente(Long.parseLong(args[0]));
            } catch (NumberFormatException e) {
                System.out.println("Use java Main ou java Main <semente numérica>.");
                return;
            }
        }
        try {
            new Jogo().iniciar();
        } catch (NoSuchElementException e) {
            System.out.println("Entrada encerrada. Fim da partida.");
        }
    }
}
