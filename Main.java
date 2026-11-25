
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Mago jogador = new Mago("Merlin", 70, 70, 12, 2);
        Mago morgana = new Mago("Morgana", 70, 70, 12, 2);

        while(true){
            System.out.println("----A BATALHA INICIOU----\n\n");
            
            while(true){
            
                System.out.println("Escolha sua acao: \n1-Lancar fireball\n2-Ataque de cajado\n");
                int escolha = sc.nextInt();
            
                if(escolha == 1){
                    try {
                        jogador.bolaDeFogo(morgana);
                        System.out.println("Você lançou Bola de Fogo em Morgana!");
                        System.out.println("Morgana recebeu " + (morgana.getVidaMaxima() - morgana.getVidaAtual()) + " de dano!");
                        break;
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                        continue;
                        }
                    
                } else if (escolha == 2){
                    jogador.ataqueBasico(morgana);
                    System.out.println("Voce atacou Morgana com seu cajado!");
                    System.out.println("Morgana recebeu " + (morgana.getVidaMaxima() - morgana.getVidaAtual()) + " de dano!");
                    break;
                } else {
                    System.out.println("Escolha invalida! Tente novamente.");
                }
            }
            if(!morgana.estaVivo()){
                System.out.println("Voce venceu a batalha!");
                break;
            }
            
            System.out.println("Morgana esta viva! Ela contra-ataca!\n");
          
            morgana.ataqueBasico(jogador);
            System.out.println("Voce recebeu " + (jogador.getVidaMaxima() - jogador.getVidaAtual()) + " de dano!");
            
            if(!jogador.estaVivo()){
                System.out.println("Voce perdeu a batalha!");
                break;
            }
            jogador.recuperarMana();
            morgana.recuperarMana();
            System.out.println("Voce e seu adversario recuperaram 10 de mana\n");
        }

    sc.close();
    }
}
