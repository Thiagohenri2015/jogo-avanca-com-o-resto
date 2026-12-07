# Avança com o Resto

Jogo educativo em Java para praticar divisão inteira, com interface gráfica em Swing, para dois jogadores.

## Como jogar

1. O jogador da vez lança o dado.
2. Divide o número da casa em que está pelo valor do dado e informa o quociente e o resto.
3. Se acertar, avança o número de casas igual ao resto.
4. Se errar, ou se o movimento ultrapassar o fim, perde a vez.
5. Vence quem chegar à última casa.

## Tecnologias e conceitos

- Java e Swing
- Orientação a objetos e exceções
- Estruturas de dados implementadas do zero em `src/ds`: lista encadeada (usada no tabuleiro), lista duplamente ligada, lista circular, skip list, fila e pilha

## Como executar

Com o JDK instalado, na pasta do projeto:

```bash
javac -encoding UTF-8 -d out -sourcepath src src/TelaJogo.java
java -cp out TelaJogo
```
