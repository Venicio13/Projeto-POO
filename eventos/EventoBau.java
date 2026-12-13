package eventos;

import personagens.Personagem;
import personagens.Mago;
import itens.Item;
import itens.PocaoVida;
import itens.PocaoMana;
import itens.ElixirDefesa;
import itens.ElixirForca;
import util.Entrada;

public class EventoBau implements Evento {

    @Override
    public void executar(Personagem jogador) {
        System.out.println("\n=========================================");
        System.out.println("Evento: Baú misterioso");
        System.out.println("=========================================");
        System.out.println("O baú de suprimentos da caravana está preso entre raízes. Alguém mexeu na fechadura.");
        System.out.println("1 - Abrir o baú");
        System.out.println("2 - Ignorar e seguir em frente");
        System.out.print("Sua escolha (1 ou 2): ");

        int escolha = Entrada.lerOpcao(1, 2);
        if (escolha == 2) {
            System.out.println("\nVocê decide não arriscar e continua seu caminho.");
            System.out.println("=========================================");
            return;
        }

        int sorteio = util.Sorteio.indice(100);
        if (sorteio < 25) {
            int dano = 12;
            jogador.receberDano(dano);
            System.out.println("\nO baú estava protegido por uma armadilha de dardos.");
            System.out.println("Você perdeu " + dano + " pontos de vida. Vida atual: "
                    + Math.max(0, jogador.getVidaAtual()) + "/" + jogador.getVidaMaxima());
        } else {
            Item item;
            if (sorteio < 50) {
                item = new PocaoVida();
            } else if (sorteio < 70) {
                item = jogador instanceof Mago ? new PocaoMana() : new PocaoVida();
            } else if (sorteio < 85) {
                item = new ElixirForca();
            } else {
                item = new ElixirDefesa();
            }
            jogador.getInventario().adicionarItem(item);
            System.out.println("\nVocê encontrou: " + item.getNome() + " (guardado no inventário).");
        }
        System.out.println("=========================================");
    }
}
