# O Sino de Valebruma

RPG de turnos em Java para a terceira avaliação de Programação Orientada a Objetos. Escolha um herói, quebre as oito correntes que prendem o sino e enfrente Baphomet para guiar as crianças de volta à vila.

## Como jogar

Use a branch [main](https://github.com/Venicio13/Projeto-POO/tree/main) e um JDK com `javac` e `java` disponíveis no terminal. O projeto foi testado com o JDK 21.

### Interface gráfica no Windows

Baixe o projeto completo e extraia o ZIP ou clone o repositório. Com o JDK 21 instalado, abra a pasta [interface-grafica](interface-grafica/README.md) e dê dois cliques em `Jogar.bat`. Na primeira execução, o atalho compila o jogo e cria `Valebruma.jar` automaticamente.

### Terminal

Na pasta raiz do projeto, execute os comandos em linhas separadas.

```sh
javac -encoding UTF-8 Main.java
java Main
```

Digite o nome do herói e escolha a classe pelo número. Em cada etapa, digite `1` para explorar, `2` para conferir os atributos, `3` para abrir o inventário ou `4` para sair. Durante o combate, siga o menu de ações da sua classe.

Para repetir uma partida com a mesma sequência de sorteios, use uma semente numérica e repita as mesmas escolhas.

```sh
java Main 2
```

## Classes jogáveis

| Opção | Classe | Vida | Ataque | Defesa | Habilidades |
| --- | --- | ---: | ---: | ---: | --- |
| 1 | Guerreiro | 100 | 15 | 7 | Prepara o golpe pesado e o libera automaticamente no turno seguinte. A postura defensiva concede +3 de defesa por três rodadas. |
| 2 | Mago | 90 | 21 | 9 | Começa com 100 de mana. A bola de fogo custa 20. Recupera 10 por rodada e mais 10 ao meditar. |
| 3 | Arqueiro | 100 | 19 | 8 | Cada ataque básico gera 1 de foco. O tiro preciso consome 2 de foco e dobra o ataque antes de descontar a defesa. |

## Campanha

A campanha tem 14 etapas. O jogo intercala oito batalhas com cinco eventos de apoio e escolha. Cada vitória contra um guardião quebra uma corrente e recupera até 20 de vida.

Na última etapa, o herói recupera toda a vida e o Mago também recupera a mana. A Porta do Inferno e Baphomet são enfrentados em sequência, sem outra restauração automática entre os dois combates.

## Organização do código

| Arquivo ou pasta | Responsabilidade |
| --- | --- |
| `Main.java` | Lê a semente opcional e inicia o jogo. |
| `Jogo.java` | Cria o herói, registra os eventos e controla a exploração. |
| `personagens/` | Define a interface `Combatente`, a classe abstrata `Personagem` e os três heróis. |
| `Inimigos/` | Define os adversários, seus ataques especiais e as fases do chefe. |
| `eventos/` | Sorteia encontros, conduz as batalhas e aplica as escolhas do jogador. |
| `itens/` | Gerencia inventário, poções e elixires. |
| `util/` | Centraliza a leitura do teclado e os sorteios. |

## Diagrama de classes UML

[Ver todos os diagramas e a legenda](docs/uml/README.md) · [Personagens](docs/uml/personagens.svg) · [Eventos](docs/uml/eventos.svg) · [Inimigos](docs/uml/inimigos.svg) · [Inventário](docs/uml/itens.svg)

![Visão geral das classes de O Sino de Valebruma](docs/uml/projeto.svg)

## Programação orientada a objetos

O método `Personagem.ataqueBasico(Combatente alvo)` consulta a defesa pelo contrato de `Combatente`. O adaptador `InimigoCombatenteAdapter` permite que os heróis ataquem inimigos pela mesma interface.

O Arqueiro sobrescreve `ataqueBasico` para executar o ataque herdado e acumular foco. O Guerreiro sobrescreve `getDefesa` para somar o bônus temporário sem alterar a defesa permanente.

## Equipe

- **Venício** — personagens jogáveis e integração do fluxo da campanha.
- **Daniel** — inimigos e habilidades dos adversários.
- **Gonça** — eventos, itens e inventário.
