package eventos;

import personagens.Personagem;
import util.Entrada;

public class EventoForja implements Evento {

    @Override
    public void executar(Personagem jogador) {
        System.out.println("\n=========================================");
        System.out.println("Evento: Forja abandonada");
        System.out.println("=========================================");
        System.out.println("Na oficina onde fundiram o sino, as brasas ainda estão quentes. Resta metal para uma melhoria.");
        System.out.println("1 - Afiar sua arma (+2 de ataque permanente)");
        System.out.println("2 - Reforçar sua armadura (+2 de defesa permanente)");
        System.out.print("Sua escolha (1 ou 2): ");

        int escolha = Entrada.lerOpcao(1, 2);
        if (escolha == 1) {
            jogador.setAtaque(jogador.getAtaque() + 2);
            System.out.println("\nVocê aprimorou seu equipamento ofensivo. Ataque atual: " + jogador.getAtaque());
        } else {
            jogador.melhorarDefesa(2);
            System.out.println("\nVocê reforçou sua proteção. Defesa atual: " + jogador.getDefesa());
        }
        System.out.println("=========================================");
    }
}
