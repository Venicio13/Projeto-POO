package eventos;

import personagens.Personagem;
import util.Entrada;

public class EventoAltar implements Evento {

    private static final int CUSTO_VIDA = 15;

    @Override
    public void executar(Personagem jogador) {
        System.out.println("\n=========================================");
        System.out.println("Evento: Altar antigo");
        System.out.println("=========================================");
        System.out.println("No altar dos antigos sineiros, uma inscrição brilha: “Quem der seu sangue terá forças para guiar os perdidos.”");
        System.out.println("1 - Oferecer " + CUSTO_VIDA + " de vida para ganhar +3 de ataque");
        System.out.println("2 - Oferecer " + CUSTO_VIDA + " de vida para ganhar +2 de defesa");
        System.out.println("3 - Ignorar o altar");
        System.out.print("Sua escolha (1 a 3): ");

        int escolha = Entrada.lerOpcao(1, 3);
        if (escolha == 3) {
            System.out.println("\nVocê respeita o silêncio do altar e segue adiante.");
            System.out.println("=========================================");
            return;
        }

        if (jogador.getVidaAtual() <= CUSTO_VIDA) {
            System.out.println("\nSua vida atual (" + jogador.getVidaAtual() + ") é baixa demais para fazer o sacrifício.");
            System.out.println("Você se afasta do altar.");
            System.out.println("=========================================");
            return;
        }

        jogador.receberDano(CUSTO_VIDA);
        if (escolha == 1) {
            jogador.setAtaque(jogador.getAtaque() + 3);
            System.out.println("\nVocê aceita a bênção da força.");
            System.out.println("Ataque atual: " + jogador.getAtaque() + " | Vida atual: "
                    + jogador.getVidaAtual() + "/" + jogador.getVidaMaxima());
        } else {
            jogador.melhorarDefesa(2);
            System.out.println("\nVocê aceita a bênção da resistência.");
            System.out.println("Defesa atual: " + jogador.getDefesa() + " | Vida atual: "
                    + jogador.getVidaAtual() + "/" + jogador.getVidaMaxima());
        }
        System.out.println("=========================================");
    }
}
