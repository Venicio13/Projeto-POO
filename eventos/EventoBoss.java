package eventos;

import personagens.Personagem;
import Inimigos.Baphomet;
import Inimigos.PortaInferno;

public class EventoBoss implements Evento {

    @Override
    public void executar(Personagem jogador) {
        System.out.println("\n=========================================");
        System.out.println("Evento: A Porta do Inferno");
        System.out.println("=========================================");
        System.out.println("As oito correntes quebradas se arrastam pelo chão até a Porta do Inferno.");
        System.out.println("Pelas frestas do ferro em brasa, você vê a torre. Do bosque vem o assobio de Lia.");

        jogador.setVidaAtual(jogador.getVidaMaxima());
        System.out.println("O sinal de Lia renova suas forças. Vida restaurada.");
        if (jogador instanceof personagens.Mago mago) {
            mago.setManaAtual(mago.getManaMaxima());
            System.out.println("Mana restaurada.");
        }
        boolean venceuPorta = EventoBatalha.combater(jogador, new PortaInferno());
        if (!venceuPorta || !jogador.estaVivo()) {
            return;
        }

        System.out.println("\n=========================================");
        System.out.println("Evento Chefe: Baphomet, o Torturador de Almas");
        System.out.println("=========================================");
        System.out.println("Baphomet segura a corda do sino. — Dê meia-volta, " + jogador.getNome() + ". Ainda dá tempo de salvar a própria pele.");

        boolean venceuBoss = EventoBatalha.combater(jogador, new Baphomet());
        if (venceuBoss && jogador.estaVivo()) {
            System.out.println("Baphomet se desfaz em cinzas. A corda do sino balança ao alcance da sua mão.");
        }
    }
}
