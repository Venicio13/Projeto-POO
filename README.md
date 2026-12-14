# O Sino de Valebruma | Venício

Esta branch reúne os personagens jogáveis e o fluxo da campanha do projeto de Programação Orientada a Objetos.

## Arquivos

- `Main.java` lê a semente opcional e chama `Jogo.iniciar()`.
- `Jogo.java` cria o herói, registra os eventos e controla a exploração até a vitória ou derrota.
- `util/Entrada.java` lê o nome e valida as opções numéricas dos menus.
- `util/Sorteio.java` controla os sorteios da campanha e do combate.
- `personagens/Combatente.java` define as operações de combate.
- `personagens/Personagem.java` reúne nome, vida atual, vida máxima, ataque, defesa e inventário.
- `personagens/Guerreiro.java`, `Mago.java` e `Arqueiro.java` implementam as habilidades de cada classe.

## Como executar

Os arquivos desta branch dependem dos pacotes `Inimigos`, `eventos` e `itens`. Para compilar e jogar, use o [projeto completo na main](https://github.com/Venicio13/Projeto-POO/tree/main).

Com o JDK 21 instalado, execute na raiz do repositório clonado.

```sh
git switch main
javac -encoding UTF-8 Main.java
java Main
```

Para testar com uma semente fixa, execute `java Main 2`.
