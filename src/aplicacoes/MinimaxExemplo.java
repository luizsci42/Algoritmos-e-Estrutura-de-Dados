package aplicacoes;

import estruturas.ArvoreBinariaBusca;

/**
 * Exemplo de aplicação de árvores para o algoritmo Minimax.
 * O algoritmo Minimax é utilizado em jogos de dois jogadores (soma zero) para
 * escolher a jogada ótima, alternando entre níveis que maximizam (MAX) e
 * minimizam (MIN) a pontuação a partir dos valores nos nós folha da árvore de decisão.
 *
 * TODO: Implementar o algoritmo Minimax percorrendo a árvore de decisão
 * (atualmente a classe apenas cria uma árvore com valores de exemplo e a percorre em pré-ordem).
 */
public class MinimaxExemplo {
    ArvoreBinariaBusca jogo = new ArvoreBinariaBusca();

    public void iniciar() {
        jogo.adicionar(17);
        jogo.adicionar(15);
        jogo.adicionar(90);
        jogo.adicionar(1);
        jogo.adicionar(95);
        jogo.adicionar(55);
        jogo.adicionar(12);

        // Percorre a árvore em pré-ordem: raiz, sub-arvore esquerda e sub-arvore direita
        jogo.preOrdem();
    }

    public static void main(String[] args) {
        MinimaxExemplo minimax = new MinimaxExemplo();
        minimax.iniciar();
    }
}
