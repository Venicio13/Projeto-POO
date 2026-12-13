package itens;

import personagens.Personagem;
import util.Entrada;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Inventario {

    public static class Slot {
        private final Item item;
        private int quantidade;

        public Slot(Item item, int quantidade) {
            this.item = item;
            this.quantidade = quantidade;
        }

        public Item getItem() {
            return item;
        }

        public int getQuantidade() {
            return quantidade;
        }

        private void adicionar(int qtd) {
            this.quantidade += qtd;
        }

        private void removerUm() {
            this.quantidade--;
        }
    }

    private final List<Slot> slots;

    public Inventario() {
        this.slots = new ArrayList<>();
    }

    public void adicionarItem(Item item) {
        adicionarItem(item, 1);
    }

    public void adicionarItem(Item item, int quantidade) {
        if (item == null || quantidade <= 0) {
            return;
        }

        for (Slot slot : slots) {
            if (slot.getItem().getNome().equalsIgnoreCase(item.getNome())) {
                slot.adicionar(quantidade);
                return;
            }
        }

        slots.add(new Slot(item, quantidade));
    }

    public boolean usarItem(int indiceZeroBased, Personagem jogador) {
        if (indiceZeroBased < 0 || indiceZeroBased >= slots.size()) {
            return false;
        }

        Slot slot = slots.get(indiceZeroBased);
        boolean consumido = slot.getItem().usar(jogador);
        if (consumido) {
            slot.removerUm();
            if (slot.getQuantidade() <= 0) {
                slots.remove(indiceZeroBased);
            }
        }
        return consumido;
    }

    public boolean estaVazio() {
        return slots.isEmpty();
    }

    public int getQuantidadeTipos() {
        return slots.size();
    }

    public List<Slot> getSlots() {
        return Collections.unmodifiableList(slots);
    }

    public void exibir() {
        System.out.println("-----------------------------------------");
        System.out.println("Inventário:");
        if (slots.isEmpty()) {
            System.out.println("O inventário está vazio.");
        } else {
            for (int i = 0; i < slots.size(); i++) {
                Slot slot = slots.get(i);
                System.out.println((i + 1) + " - " + slot.getItem().getNome()
                        + " (x" + slot.getQuantidade() + ") - " + slot.getItem().getDescricao());
            }
        }
        System.out.println("-----------------------------------------");
    }

    /**
     * Abre o menu interativo do inventário.
     * Retorna true se um item foi consumido, false caso contrário.
     */
    public boolean abrirMenu(Personagem jogador) {
        exibir();
        if (slots.isEmpty()) {
            return false;
        }

        System.out.println("0 - Voltar");
        System.out.print("Escolha um item para usar (0 a " + slots.size() + "): ");
        int escolha = Entrada.lerOpcao(0, slots.size());
        if (escolha == 0) {
            return false;
        }

        return usarItem(escolha - 1, jogador);
    }
}
