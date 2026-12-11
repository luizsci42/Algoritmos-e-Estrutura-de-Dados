package aplicacoes;

import estruturas.Arvore;
import utils.Vertice;


/**
 * Problema das N Rainhas (N-Queens) utilizando a estratégia de Backtracking.
 *
 * <p>Contexto do problema:
 * O objetivo é posicionar N rainhas em um tabuleiro de xadrez de dimensão N x N
 * de forma que nenhuma rainha possa atacar outra. Como no xadrez a rainha se move
 * na horizontal, vertical e diagonais, duas rainhas não podem compartilhar a mesma
 * linha, a mesma coluna nem a mesma diagonal.
 *
 * <p>Abordagem:
 * A solução utiliza Backtracking (baseado em Busca em Profundidade) sobre uma árvore
 * de espaço de estados: cada nível representa a escolha de posição de uma rainha e
 * caminhos que violam as restrições são descartados (poda), retrocedendo para tentar
 * novas posições até encontrar uma configuração válida.
 */
public class NRainhas {
    private int tabuleiro[][];

    public NRainhas(int numeroRainhas) {
        tabuleiro = new int[numeroRainhas][numeroRainhas];

        for (int i = 0; i < numeroRainhas; i++) {
            for (int j = 0; j < numeroRainhas; j++) {
                tabuleiro[i][j] = 0;
            }
        }
    }

    public int[][] getTabuleiro() {
        return this.tabuleiro;
    }

    public int[][] run(int n) {
        int[][] solucao = new int[n][n];

        Arvore stateSpaceTree = new Arvore();
        Vertice estadoInicial = stateSpaceTree.getRaiz();

        /* O nó raiz é o tabuleiro vazio.
            Os filhos do nó raiz, vão ser todas as possibilidades de alocação da primeira rainha
            Assim sucessivamente
            Precisamos também definir as restrições:
                1. Cada n rainha deve estar na linha n-1
                2. A coluna ocupada por uma rainha r não pode ser ocupada por outra rainha
                3. A diagonal ocupada por uma rainha r não pode ser ocupada por outra rainha
        */
        estadoInicial.setValor(this.tabuleiro);
        
        for (int rainha = 0; rainha < n; rainha++) { // Para cada uma das rainhas
            for(int col = 0; col < n; col++) { // Passe por cada uma das colunas
                tabuleiro[rainha][col] = 1;
            }
        }

        return solucao;
    }

    public static void main(String[] args) {
        int[][] tabuleiro;
        int n = 10;
        NRainhas nRainhas = new NRainhas(n);

        tabuleiro = nRainhas.getTabuleiro();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(tabuleiro[i][j] + " ");
            }
            System.out.println();
        }
    }
}
