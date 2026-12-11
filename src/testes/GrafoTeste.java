package testes;

import java.util.List;
import estruturas.Grafo;
import utils.Vertice;

import static testes.TesteUnitario.assertEquals;
import static testes.TesteUnitario.assertMatrizEquals;
import static testes.TesteUnitario.assertNotNull;
import static testes.TesteUnitario.assertTrue;
import static testes.TesteUnitario.capturarSaida;

/**
 * Testes unitários para os métodos implementados da classe Grafo:
 * construtores, adicionarVertice(), listaDeAdjacencia(), matrizAdjacencia(),
 * dijkstra() e getters (getVertices(), getArestas(), getTamanho()).
 */
public class GrafoTeste {

    /* Criação do grafo e getters */

    public static void testarCriacaoGrafoVazio() {
        Grafo grafo = new Grafo();

        assertEquals(0, grafo.getTamanho(), "Um grafo vazio deve ter tamanho 0");
    }

    public static void testarCriacaoGrafoComVerticeIsolado() {
        Vertice a = new Vertice("a", 10);
        Grafo grafo = new Grafo(a);

        assertEquals(1, grafo.getTamanho(), "Grafo com um unico vertice isolado deve ter tamanho 1");
        assertNotNull(grafo.getVertices(), "Lista de vertices nao deve ser nula");
        assertTrue(grafo.getVertices().contains(a), "Grafo deve conter o vertice 'a'");
    }

    public static void testarCriacaoGrafoComVizinhosDiretos() {
        Vertice v = new Vertice("v", 15);
        Vertice w = new Vertice("w", 30);
        Vertice x = new Vertice("x", 2);

        v.adicionarVizinho(w);
        v.adicionarVizinho(x);

        Grafo grafo = new Grafo(v);

        assertEquals(3, grafo.getTamanho(), "Grafo com 'v' ligado a 'w' e 'x' deve ter tamanho 3");
        assertNotNull(grafo.getVertices(), "Lista de vertices nao deve ser nula");
        assertTrue(grafo.getVertices().contains(v), "Grafo deve conter o vertice 'v'");
        assertTrue(grafo.getVertices().contains(w), "Grafo deve conter o vertice 'w'");
        assertTrue(grafo.getVertices().contains(x), "Grafo deve conter o vertice 'x'");
        assertNotNull(grafo.getArestas(), "Lista de arestas nao deve ser nula");
        assertTrue(!grafo.getArestas().isEmpty(), "Lista de arestas nao deve estar vazia");
    }

    public static void testarCriacaoGrafoComVizinhosIndiretos() {
        // Mesmo grafo usado no metodo main de Grafo.java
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

        Grafo grafo = new Grafo(v);

        assertEquals(5, grafo.getTamanho(), "Grafo conectado com 5 vertices deve ter tamanho 5");
        assertNotNull(grafo.getVertices(), "Lista de vertices nao deve ser nula");
        assertTrue(grafo.getVertices().contains(v), "Grafo deve conter 'v'");
        assertTrue(grafo.getVertices().contains(w), "Grafo deve conter 'w'");
        assertTrue(grafo.getVertices().contains(x), "Grafo deve conter 'x'");
        assertTrue(grafo.getVertices().contains(y), "Grafo deve conter 'y'");
        assertTrue(grafo.getVertices().contains(z), "Grafo deve conter o vertice indireto 'z'");
    }

    /* adicionarVertice() */

    public static void testarAdicionarVerticeEmGrafoVazio() {
        Grafo grafo = new Grafo();
        Vertice a = new Vertice("a", 1);
        Vertice b = new Vertice("b", 2);
        a.adicionarVizinho(b);

        grafo.adicionarVertice(a);

        assertEquals(2, grafo.getTamanho(), "Grafo deve ter tamanho 2 apos adicionar vertice conectado a outro");
        assertTrue(grafo.getVertices().contains(a), "Grafo deve conter 'a'");
        assertTrue(grafo.getVertices().contains(b), "Grafo deve conter 'b'");
    }

    public static void testarAdicionarNovoVerticeEmGrafoExistente() {
        Vertice a = new Vertice("a", 1);
        Vertice b = new Vertice("b", 2);
        a.adicionarVizinho(b);

        Grafo grafo = new Grafo(a);
        Vertice c = new Vertice("c", 3);
        grafo.adicionarVertice(c);

        assertEquals(3, grafo.getTamanho(), "Tamanho do grafo deve ser 3 apos adicionar novo vertice 'c'");
        assertTrue(grafo.getVertices().contains(c), "Grafo deve conter o novo vertice 'c'");
    }

    /* listaDeAdjacencia() */

    public static void testarListaDeAdjacenciaComConexoes() {
        Vertice v = new Vertice("v", 15);
        Vertice w = new Vertice("w", 30);
        Vertice x = new Vertice("x", 2);

        v.adicionarVizinho(w);
        v.adicionarVizinho(x);

        Grafo grafo = new Grafo(v);
        String saida = capturarSaida(grafo::listaDeAdjacencia);

        assertTrue(saida.contains("v -> "), "Saida deve exibir o vertice 'v'");
        assertTrue(saida.contains("(w, 30)"), "Saida deve exibir vizinho 'w' com valor 30");
        assertTrue(saida.contains("(x, 2)"), "Saida deve exibir vizinho 'x' com valor 2");
        assertTrue(saida.contains("w -> (v, 15)"), "Saida deve exibir a ligacao simetrica de 'w' para 'v'");
        assertTrue(saida.contains("x -> (v, 15)"), "Saida deve exibir a ligacao simetrica de 'x' para 'v'");
    }

    public static void testarListaDeAdjacenciaEmGrafoVazio() {
        Grafo grafo = new Grafo();
        String saida = capturarSaida(grafo::listaDeAdjacencia);

        assertNotNull(saida, "listaDeAdjacencia() em grafo vazio nao deve lançar excecao");
    }

    /* matrizAdjacencia() */

    public static void testarMatrizAdjacenciaGrafoVazio() {
        Grafo grafo = new Grafo();
        Object[][] matriz = grafo.matrizAdjacencia();

        Object[][] esperada = new Object[0][0];
        assertMatrizEquals(esperada, matriz, "Matriz de adjacencia de um grafo vazio deve ser 0x0");
    }

    public static void testarMatrizAdjacenciaVerticeIsolado() {
        Vertice a = new Vertice("a", 1);
        Grafo grafo = new Grafo(a);

        Object[][] matriz = grafo.matrizAdjacencia();
        Object[][] esperada = {
            { 0 }
        };

        assertMatrizEquals(esperada, matriz, "Matriz de adjacencia de um vertice isolado deve ser [[0]]");
    }

    public static void testarMatrizAdjacenciaDoisVerticesConectados() {
        Vertice a = new Vertice("a", 1);
        Vertice b = new Vertice("b", 2);
        a.adicionarVizinho(b);

        Grafo grafo = new Grafo(a);
        Object[][] matriz = grafo.matrizAdjacencia();

        Object[][] esperada = {
            { 0, 1 },
            { 1, 0 }
        };

        assertMatrizEquals(esperada, matriz,
                "Matriz de adjacencia de dois vertices conectados deve ser simetrica [[0, 1], [1, 0]]");
    }

    public static void testarMatrizAdjacenciaGrafoTriangulo() {
        // Grafo completo K3: a -- b -- c -- a
        Vertice a = new Vertice("a", 1);
        Vertice b = new Vertice("b", 2);
        Vertice c = new Vertice("c", 3);

        a.adicionarVizinho(b);
        b.adicionarVizinho(c);
        c.adicionarVizinho(a);

        Grafo grafo = new Grafo(a);
        assertEquals(3, grafo.getTamanho(), "Grafo triangulo deve ter tamanho 3");

        Object[][] matriz = grafo.matrizAdjacencia();
        Object[][] esperada = {
            { 0, 1, 1 },
            { 1, 0, 1 },
            { 1, 1, 0 }
        };

        assertMatrizEquals(esperada, matriz,
                "Matriz de adjacencia de um triangulo (K3) deve ter 0 na diagonal e 1 nas demais posicoes");
    }

    public static void testarMatrizAdjacenciaGrafoNaoCompleto() {
        // Grafo:
        //   v -- w
        //   |
        //   x -- y
        Vertice v = new Vertice("v", 1);
        Vertice w = new Vertice("w", 2);
        Vertice x = new Vertice("x", 3);
        Vertice y = new Vertice("y", 4);

        v.adicionarVizinho(w);
        v.adicionarVizinho(x);
        x.adicionarVizinho(y);

        Grafo grafo = new Grafo(v);
        List<Vertice> vertices = grafo.getVertices();

        assertEquals(4, grafo.getTamanho(), "Grafo deve conter todos os 4 vertices");
        assertNotNull(vertices, "Lista de vertices nao deve ser nula");

        Object[][] matriz = grafo.matrizAdjacencia();
        assertNotNull(matriz, "Matriz de adjacencia nao deve ser nula");
        assertEquals(4, matriz.length, "Matriz deve ter 4 linhas");

        int idxV = vertices.indexOf(v);
        int idxW = vertices.indexOf(w);
        int idxX = vertices.indexOf(x);
        int idxY = vertices.indexOf(y);

        assertTrue(idxV >= 0 && idxW >= 0 && idxX >= 0 && idxY >= 0,
                "Todos os vertices (v, w, x, y) devem estar presentes no grafo");

        Object[][] esperada = new Object[4][4];
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                esperada[i][j] = 0;
            }
        }
        esperada[idxV][idxW] = 1;
        esperada[idxW][idxV] = 1;
        esperada[idxV][idxX] = 1;
        esperada[idxX][idxV] = 1;
        esperada[idxX][idxY] = 1;
        esperada[idxY][idxX] = 1;

        assertMatrizEquals(esperada, matriz,
                "Matriz de adjacencia deve refletir corretamente conexoes, ausencias de aresta e simetria");
    }

    /* dijkstra() */

    public static void testarDijkstraSemPesosNasArestas() {
        Vertice a = new Vertice("a", 1);
        Vertice b = new Vertice("b", 2);
        Vertice c = new Vertice("c", 3);
        a.adicionarVizinho(b);
        a.adicionarVizinho(c);

        Grafo grafo = new Grafo(a);
        // Arestas criadas por adicionarVizinho possuem peso null;
        // dijkstra() usa Quicksort -> Aresta.compareTo(Float.compare), expondo NPE se peso nao for tratado.
        grafo.dijkstra(grafo, a);
    }

    public static TesteUnitario executarTodos() {
        TesteUnitario runner = new TesteUnitario("GrafoTeste");

        runner.executar("Criacao de grafo vazio", GrafoTeste::testarCriacaoGrafoVazio);
        runner.executar("Criacao de grafo com vertice isolado", GrafoTeste::testarCriacaoGrafoComVerticeIsolado);
        runner.executar("Criacao de grafo com vizinhos diretos", GrafoTeste::testarCriacaoGrafoComVizinhosDiretos);
        runner.executar("Criacao de grafo com vizinhos indiretos", GrafoTeste::testarCriacaoGrafoComVizinhosIndiretos);
        runner.executar("adicionarVertice() em grafo vazio", GrafoTeste::testarAdicionarVerticeEmGrafoVazio);
        runner.executar("adicionarVertice() em grafo ja populado", GrafoTeste::testarAdicionarNovoVerticeEmGrafoExistente);
        runner.executar("listaDeAdjacencia() com conexoes", GrafoTeste::testarListaDeAdjacenciaComConexoes);
        runner.executar("listaDeAdjacencia() em grafo vazio", GrafoTeste::testarListaDeAdjacenciaEmGrafoVazio);
        runner.executar("matrizAdjacencia() em grafo vazio", GrafoTeste::testarMatrizAdjacenciaGrafoVazio);
        runner.executar("matrizAdjacencia() com vertice isolado", GrafoTeste::testarMatrizAdjacenciaVerticeIsolado);
        runner.executar("matrizAdjacencia() com dois vertices conectados", GrafoTeste::testarMatrizAdjacenciaDoisVerticesConectados);
        runner.executar("matrizAdjacencia() em grafo triangulo (K3)", GrafoTeste::testarMatrizAdjacenciaGrafoTriangulo);
        runner.executar("matrizAdjacencia() em grafo nao completo com 4 vertices", GrafoTeste::testarMatrizAdjacenciaGrafoNaoCompleto);
        runner.executar("dijkstra() em grafo com arestas sem peso", GrafoTeste::testarDijkstraSemPesosNasArestas);

        runner.exibirResumo();
        return runner;
    }

    public static void main(String[] args) {
        TesteUnitario resultado = executarTodos();
        if (resultado.getTotalFalharam() > 0) {
            System.exit(1);
        }
    }
}
