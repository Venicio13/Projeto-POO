package eventos;

import personagens.Personagem;
import personagens.Combatente;
import personagens.Mago;
import personagens.Guerreiro;
import Inimigos.Inimigo;

/**
 * Adapter para permitir que classes que herdam de Inimigo sejam
 * tratadas como Combatente, integrando polimorficamente com Personagem,
 * Guerreiro e Mago.
 */
public class InimigoCombatenteAdapter implements Combatente {

    private final Inimigo inimigo;

    public InimigoCombatenteAdapter(Inimigo inimigo) {
        if (inimigo == null) {
            throw new IllegalArgumentException("Inimigo não pode ser nulo.");
        }
        this.inimigo = inimigo;
    }

    @Override
    public void ataqueBasico(Combatente alvo) {
        int dano = inimigo.atacar();
        int danoEfetivo = Math.max(0, dano - alvo.getDefesa());
        alvo.receberDano(danoEfetivo);
    }

    @Override
    public void receberDano(int danoBruto) {
        // Como Inimigo.recebeDano desconta a defesaBase internamente,
        // compensamos para que o dano recebido pelo Combatente seja exato:
        if (danoBruto > 0) {
            inimigo.recebeDano(danoBruto + inimigo.getDefesaBase());
        }
    }

    @Override
    public boolean estaVivo() {
        return inimigo.estaVivo();
    }

    @Override
    public int getDefesa() {
        return inimigo.getDefesaBase();
    }

    @Override
    public int getVidaAtual() {
        return inimigo.getVidaAtual();
    }

    public Inimigo getInimigo() {
        return inimigo;
    }
}
