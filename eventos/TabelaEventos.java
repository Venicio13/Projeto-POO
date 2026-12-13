package eventos;

import java.util.ArrayList;
import util.Sorteio;
import java.util.Collections;
import java.util.List;

public class TabelaEventos {

    private final List<Evento> eventos;

    public TabelaEventos() {
        this.eventos = new ArrayList<>();
    }

    public void adicionarEvento(Evento evento) {
        if (evento != null) {
            this.eventos.add(evento);
        }
    }

    public Evento sortearEvento() {
        if (eventos.isEmpty()) {
            return null;
        }
        List<Evento> batalhas = new ArrayList<>();
        List<Evento> apoio = new ArrayList<>();
        for (Evento evento : eventos) {
            if (evento instanceof EventoBatalha) {
                batalhas.add(evento);
            } else if (!(evento instanceof EventoBoss)) {
                apoio.add(evento);
            }
        }
        if (batalhas.isEmpty() && apoio.isEmpty()) {
            return eventos.remove(0);
        }

        // Distribui os cinco eventos de apoio entre os oito combates.
        boolean usarApoio = !apoio.isEmpty() && (batalhas.isEmpty()
                || batalhas.size() * 5 < apoio.size() * 8);
        List<Evento> grupo = usarApoio ? apoio : batalhas;
        Evento escolhido = grupo.get(Sorteio.indice(grupo.size()));
        eventos.remove(escolhido);
        return escolhido;
    }

    public List<Evento> getEventos() {
        return Collections.unmodifiableList(eventos);
    }

    public int getQuantidadeEventos() {
        return eventos.size();
    }

    public boolean estaVazia() {
        return eventos.isEmpty();
    }
}
