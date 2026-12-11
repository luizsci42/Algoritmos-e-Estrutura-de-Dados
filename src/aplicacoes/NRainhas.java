package aplicacoes;

import estruturas.Arvore;
import utils.Vertice;


/*
 * Implementação das n rainhas com o uso da estratégia de Backtracking.
 * Lembrando que o backtracking utiliza Busca em Profundidade.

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
