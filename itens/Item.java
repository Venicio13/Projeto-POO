package itens;

import personagens.Personagem;

public abstract class Item {

    private final String nome;
    private final String descricao;

    public Item(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    /**
     * Aplica o efeito do item no personagem.
     * Retorna true se o item foi utilizado e deve ser consumido.
     */
    public abstract boolean usar(Personagem jogador);
}
