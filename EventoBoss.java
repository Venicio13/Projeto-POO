import Inimigos.Baphomet;
import Inimigos.PortaInferno;

public class EventoBoss implements Evento {

    @Override
    public void executar(Personagem jogador) {
        System.out.println("\n=========================================");
        System.out.println("Evento: A Porta do Inferno");
        System.out.println("=========================================");
        System.out.println("Diante de você ergue-se uma imensa porta de ferro envolta em chamas.");
        System.out.println("Para avançar, será preciso derrubá-la.");

        boolean venceuPorta = EventoBatalha.combater(jogador, new PortaInferno());
        if (!venceuPorta || !jogador.estaVivo()) {
            return;
        }

        System.out.println("\n=========================================");
        System.out.println("Evento Chefe: Baphomet, o Torturador de Almas");
        System.out.println("=========================================");
        System.out.println("Com a queda da porta, o ar fica pesado e uma presença sombria surge das profundezas.");

        boolean venceuBoss = EventoBatalha.combater(jogador, new Baphomet());
        if (venceuBoss && jogador.estaVivo()) {
            System.out.println("Você derrotou o grande chefe da masmorra.");
        }
    }
}
