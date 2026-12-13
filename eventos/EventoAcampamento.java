package eventos;

import personagens.Personagem;
import personagens.Mago;
import util.Entrada;

public class EventoAcampamento implements Evento {

    @Override
    public void executar(Personagem jogador) {
        System.out.println("\n=========================================");
        System.out.println("Evento: Acampamento tranquilo");
        System.out.println("=========================================");
        System.out.println("Os carroceiros montaram um acampamento. Um deles vigia a trilha enquanto você se prepara.");
        System.out.println("1 - Descansar (recupera até 25 de vida" + (jogador instanceof Mago ? " e 20 de mana)" : ")"));
        System.out.println("2 - Treinar técnicas de combate (+1 de ataque permanente)");
        System.out.print("Sua escolha (1 ou 2): ");

        int escolha = Entrada.lerOpcao(1, 2);
        if (escolha == 1) {
            int vidaAntes = jogador.getVidaAtual();
            int novaVida = Math.min(jogador.getVidaMaxima(), vidaAntes + 25);
            jogador.setVidaAtual(novaVida);
            System.out.println("\nVocê descansou e recuperou " + (novaVida - vidaAntes) + " pontos de vida.");
            System.out.println("Vida atual: " + jogador.getVidaAtual() + "/" + jogador.getVidaMaxima());

            if (jogador instanceof Mago) {
                Mago mago = (Mago) jogador;
                int manaAntes = mago.getManaAtual();
                mago.recuperarMana();
                mago.recuperarMana();
                System.out.println("Você também recuperou " + (mago.getManaAtual() - manaAntes) + " pontos de mana.");
                System.out.println("Mana atual: " + mago.getManaAtual() + "/" + mago.getManaMaxima());
            }
        } else {
            jogador.setAtaque(jogador.getAtaque() + 1);
            System.out.println("\nVocê praticou seus golpes e ficou mais forte. Ataque atual: " + jogador.getAtaque());
        }
        System.out.println("=========================================");
    }
}
