# O Sino de Valebruma — edição gráfica

Abra **Jogar.bat** com dois cliques no Windows. Use o JDK 21. A janela funciona sem conexão de rede e o jogo original continua disponível pelo terminal.

1. Digite um nome e clique na classe desejada. Um nome em branco usa “Herói”.
2. Escolha **Explorar** para avançar. Durante a batalha, clique na ação desejada. Consulte a barra de recursos quando uma habilidade estiver indisponível.
3. Abra o inventário para usar um item. No combate, consumir um item custa uma ação.
4. Ao final, escolha **Nova partida** para voltar à seleção de classe.

## Compilar e testar

O arquivo `Valebruma.jar` inclui as imagens, o jogo e a janela Swing. Para atualizar o executável depois de editar o código, execute **Compilar.bat**. No primeiro uso sem o JAR, o atalho de jogo também compila a interface.

Pelo terminal do VS Code, na raiz do projeto, use uma semente opcional para repetir uma partida.

```powershell
.\interface-grafica\Compilar.bat
java -jar interface-grafica/Valebruma.jar 2
```

## Integração

`Valebruma.java` executa `Jogo.iniciar()` em uma thread separada. As escolhas dos botões alimentam a entrada do jogo, e a tela interpreta o texto gerado pelos menus. Os atributos vêm do personagem da partida. Ao alterar os textos dos menus ou a numeração das opções em Java, confira também o método `mostrar`. O jogo não salva partidas ao fechar.
