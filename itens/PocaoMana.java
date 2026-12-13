package itens;

import personagens.Personagem;
import personagens.Mago;

public class PocaoMana extends Item {

    private final int quantidadeMana;

    public PocaoMana() {
        this(30);
    }

    public PocaoMana(int quantidadeMana) {
        super("Poção de Mana", "Recupera até " + quantidadeMana + " pontos de mana (apenas Mago).");
        this.quantidadeMana = quantidadeMana;
    }

    @Override
    public boolean usar(Personagem jogador) {
        if (!(jogador instanceof Mago)) {
            System.out.println("Apenas personagens da classe Mago podem usar Poção de Mana.");
            return false;
        }

        Mago mago = (Mago) jogador;
        if (mago.getManaAtual() >= mago.getManaMaxima()) {
            System.out.println("Sua mana já está no máximo.");
            return false;
        }

        int manaAntes = mago.getManaAtual();
        int novaMana = Math.min(mago.getManaMaxima(), manaAntes + quantidadeMana);
        mago.setManaAtual(novaMana);

        System.out.println("Você bebeu a Poção de Mana e recuperou " + (novaMana - manaAntes)
                + " pontos de mana. (Mana atual: " + mago.getManaAtual() + "/" + mago.getManaMaxima() + ")");
        return true;
    }
}
