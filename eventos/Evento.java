package eventos;

import personagens.Personagem;
@FunctionalInterface
public interface Evento {
    void executar(Personagem jogador);
}
