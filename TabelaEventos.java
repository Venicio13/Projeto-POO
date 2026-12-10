import java.util.ArrayList;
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
        int indice = (int) (Math.random() * eventos.size());
        return eventos.get(indice);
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
