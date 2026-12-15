# Diagramas de classes UML

As cinco vistas mostram os 37 tipos declarados nos arquivos Java e a classe interna `Inventario.Slot`. Os compartimentos destacam os atributos e métodos relevantes para cada relação. Construtores e métodos de acesso repetitivos foram omitidos.

No VS Code, abra este arquivo e pressione **Ctrl+Shift+V** para visualizar os diagramas. Para ampliar uma imagem, abra o arquivo SVG pelo título da seção.

## Como ler

| Símbolo | Significado |
| --- | --- |
| Triângulo vazio e linha contínua | Herança. O triângulo aponta para a superclasse. |
| Triângulo vazio e linha tracejada | Implementação de uma interface. |
| Losango preenchido | Composição. O losango fica no objeto que contém as partes. |
| Seta aberta | Associação com linha contínua ou dependência com linha tracejada. |
| `1`, `0..1`, `0..*` | Um, zero ou um, zero ou mais. |
| `+`, `-`, `#` | Membro público, privado ou protegido, respectivamente. |

## [Visão geral](projeto.svg)

`Main` inicia `Jogo`, que mantém o jogador escolhido e uma tabela de eventos. Antes da escolha da classe, a referência ao jogador pode estar vazia.

![Relações entre o jogo, os personagens, os eventos e o combate](projeto.svg)

## [Personagens](personagens.svg)

Quando o combate chama `jogador.ataqueBasico(alvo)`, o Arqueiro executa o ataque herdado e acumula foco. Já o Guerreiro sobrescreve `getDefesa()` para aplicar o bônus temporário.

![Combatente, Personagem e as três classes jogáveis](personagens.svg)

## [Eventos](eventos.svg)

`TabelaEventos` armazena implementações de `Evento`. O método `executar` recebe o personagem e aplica a lógica do encontro sorteado. `EventoBoss` usa o combate de `EventoBatalha` para enfrentar a Porta do Inferno e Baphomet.

![Tabela de eventos e sete implementações de Evento](eventos.svg)

## [Inimigos](inimigos.svg)

`Inimigo.agir()` decide quando executar o ataque especial. Cada subclasse implementa `ataqueEspecial()`. O adaptador expõe o inimigo como um `Combatente`. A classe auxiliar `MainTeste` testa a Porta do Inferno.

![Adaptador e dez subclasses de Inimigo](inimigos.svg)

## [Inventário e itens](itens.svg)

Cada personagem possui um inventário. Cada `Slot` guarda um item e sua quantidade. O efeito de `usar(jogador)` depende da poção ou do elixir escolhido.

![Composição do inventário e subclasses de Item](itens.svg)
