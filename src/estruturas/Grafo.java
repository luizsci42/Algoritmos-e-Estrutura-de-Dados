package estruturas;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import utils.Aresta;
import utils.Vertice;
import ordenacao.Quicksort;


/**
 * Implementa um grafo não orientado. Para um grafo orientado, veja a classe DiGrafo.java
 * Um grafo G é uma estrutura definida como um par ordenado (V, A), em que
 * V(G) é o conjunto de vértices de G e A(G) o conjunto de arestas que conecta
 * cada vértice v pertencente a V.
 *
 * Algumas definições:
 * <b>Grafo regular</b> é aquele em uqe todos os vértices do grafo possuem o mesmo grau.
 * <b>Caminho</b> de u para v é a sequência de n+1 vértices, em que u = v0 e v = vn e vn-1 é
 * adjacente a vi (i pertencente aos inteiros).
 *
 * <b>Caminho fechado</b> é aquele que vn = v.
 *
 * <b>Caminho simples</b> o caminho em que todos os nós são distintos, exceto para o caso de vn = v0,
 * para o qual temos um caminho simples fechado.
 *
 * <b>Grafo completo</b> é aquele em que todos os grafos estão conectados; ou seja, há um caminho entre
 * quaisquer u e v pertencentes ao grafo. Um grafo completo possui n(n-1)/2 arestas, em que n é o número
 * de vértices do grafo.
 *
 * <b>Clique</b> em um grafo não direcionado, clique é um subconjunto do conjunto de vértices tal que
 * para cada dois vértices, há uma aresta que conecta dois vértices.
 *
 * <b>Arestas Múltiplas</b> é quando duas arestas diferentes conectam o mesmo par de vértices.
 *
 * <b>Loop</b> é uma aresta cujos pontos finais é o mesmo vértice.
 *
 * <b>Multi grafo</b> é um grafo com arestas múltiplas e loops.
 *
 * <b> Tamanho de um grafo</b> é o número de vértices.
 */
public class Grafo {
    // O conjunto de vértices do grafo
    private List<Vertice> vertices;
    // O conjunto de arestas do grafo
    private ArrayList<Aresta> arestas;
    // O tamanho do grafo é dado pelo número de vértices que contém
    private int tamanho;

    /**
     * Cria um grafo vazio, sem vértices.
     */
    public Grafo() {}

    public Grafo(Vertice vertice) {
        this.adicionarVertice(vertice);
    }

    public void adicionarVertice(Vertice vertice) {
        // É apenas dado um vértice inicial para que possam ser feitas as operações
        if(this.vertices == null) {
            this.vertices = new ArrayList<>();
            this.arestas = new ArrayList<>();
            this.vertices.add(vertice);
            this.arestas.addAll(vertice.getArestas());
        }
        // Para o caso de um grafo já ter um vértice,
        // pegamos todos os vizinhos dele e todos os vizinhos de vizinhos
        Vertice inicial = vertices.get(0);
        for(Aresta aresta : inicial.getArestas()) {
            Vertice vizinho = aresta.getB();
            this.vertices.add(vizinho);
            this.arestas.addAll(vizinho.getArestas());
        }
        this.tamanho = this.vertices.size();
    }

    /* Representações do grafo */

    /**
     * Mostra o grafo em uma lista de adjacência.
     * Exemplo:
     * v -> (w, 30) (x, 2) (y, 55)
     * w -> (v, 15)
     * x -> (v, 15) (y, 55) (z, 42)
     * y -> (x, 2) (v, 15)
     */
    public void listaDeAdjacencia() {
        assert this.vertices != null;
        System.out.println("Lista de adjacência (id, valor)");
        for(Vertice vertice : vertices) {
            System.out.print(vertice + " -> ");
            for(Aresta aresta : vertice.getArestas()) {
                Vertice vizinho = aresta.getB();
                System.out.print("(" + vizinho + ", " + vizinho.getValor() + ") ");
            }
            System.out.print('\n');
        }
    }

    public Object[][] matrizAdjacencia() {
        // TODO: Implementar função para gerar uma matriz de adjacência
        Object[][] matrizAdj = new Object[this.tamanho][this.tamanho];
        int indiceX = 0;
        int indiceY = 0;

        for(Vertice v1 : vertices) {
            ArrayList<Vertice> vizinhosV1 = (ArrayList<Vertice>) v1.getVizinhos();
            for(Vertice v2 : vertices) {
                if(vizinhosV1.contains(v2)) {
                    matrizAdj[indiceX][indiceY] = 1;
                }
                else {
                    matrizAdj[indiceX][indiceY] = 0;
                }
                indiceY++;
            }
            indiceX++;
        }
        return matrizAdj;
    }

    /* Algoritmos de transversão */
    // TODO: ver a seção de algoritmos de transversão de grafos e implementar
    public void buscaEmLargura() {
        // TODO: implementar busca em largura
    }

    public void buscaEmProfundidade() {
        // TODO: implementar busca em profundidade
    }

    /* Algoritmos de menor caminho */

    public void arvoreGeradoraMinima() {
        // TODO: implementar árvore geradora mínima
    }

    /**
     * Em um grafo com pesos, o algoritmo 
     * encontra o menor caminho para todos os outros vértices do grafo, 
     * a partir de um vértice inicial.
     * 
     * @param grafo O grafo com pesos
     * @param inicial
     */
    public void dijkstra(Grafo grafo, Vertice inicial) {
        Quicksort quicksort = new Quicksort();
        ArrayList<Aresta> arestasOrdenadas = quicksort.sort(arestas);

        int quantidadeArestas = arestas.size();
        int[] distancias = new int[quantidadeArestas];

        // Inicializa todas as distâncias com valor "infinito"
        for(int i = 0; i < quantidadeArestas; i++) {
            distancias[i] = Integer.MAX_VALUE;
        }

        distancias[0] = 0; // O valor da distância do vértice inicial
    }

    public void warshall() {
        // TODO: implementar algoritmo de Warshall
    }

    public void passeio(Vertice inicial, Vertice chegada) {}

    /* Getters e setters */

    public List<Aresta> getArestas() {
        return arestas;
    }

    public List<Vertice> getVertices() {
        return vertices;
    }

    public int getTamanho() {
        return this.tamanho;
    }

    public static void main(String[] args) {
        Vertice v = new Vertice("v", 15);
        Vertice w = new Vertice("w", 30);
        Vertice x = new Vertice("x", 2);
        Vertice y = new Vertice("y", 55);
        Vertice z = new Vertice("z", 42);

        v.adicionarVizinho(w);
        v.adicionarVizinho(x);
        x.adicionarVizinho(y);
        x.adicionarVizinho(z);
        y.adicionarVizinho(v);

        Grafo g = new Grafo(v);
        g.listaDeAdjacencia();
    }
}