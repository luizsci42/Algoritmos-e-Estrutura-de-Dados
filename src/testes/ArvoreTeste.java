package testes;

import estruturas.Arvore;
import utils.Vertice;

import static testes.TesteUnitario.assertEquals;
import static testes.TesteUnitario.assertNotNull;
import static testes.TesteUnitario.capturarSaida;

/**
 * Testes unitários para a classe Arvore (árvore n-ária):
 * construtor, getRaiz() e buscaProfundidade().
 */
public class ArvoreTeste {

    public static void testarCriacaoEGetRaiz() {
        Arvore arvore = new Arvore();

        assertNotNull(arvore.getRaiz(), "Arvore recem-criada deve possuir raiz nao nula");
        assertEquals("raiz", arvore.getRaiz().getNome(), "Nome da raiz padrao deve ser 'raiz'");
    }

    public static void testarBuscaProfundidadeApenasComRaiz() {
        Arvore arvore = new Arvore();
        String saida = capturarSaida(arvore::buscaProfundidade).trim();

        assertEquals("raiz", saida, "buscaProfundidade() apenas com a raiz deve imprimir somente 'raiz'");
    }

    public static void testarBuscaProfundidadeEmArvoreMultiplosNiveis() {
        // Estrutura igual ao exemplo do metodo main de Arvore.java:
        //        raiz
        //       /    \
        //      b      c
        //     / \      \
        //    d   e      f
        Arvore arvore = new Arvore();
        Vertice raiz = arvore.getRaiz();
        Vertice b = new Vertice("b");
        Vertice c = new Vertice("c");
        Vertice d = new Vertice("d");
        Vertice e = new Vertice("e");
        Vertice f = new Vertice("f");

        raiz.adicionarVizinho(b);
        raiz.adicionarVizinho(c);
        b.adicionarVizinho(d);
        b.adicionarVizinho(e);
        c.adicionarVizinho(f);

        String saida = capturarSaida(arvore::buscaProfundidade);
        String normalizada = saida.trim().replace("\r\n", "\n").replace("\r", "\n");
        String esperada = "raiz\nb\nd\ne\nc\nf";

        assertEquals(esperada, normalizada,
                "buscaProfundidade() deve visitar os nos em pre-ordem DFS: raiz, b, d, e, c, f");
    }

    public static TesteUnitario executarTodos() {
        TesteUnitario runner = new TesteUnitario("ArvoreTeste");

        runner.executar("Criacao da arvore e getRaiz()", ArvoreTeste::testarCriacaoEGetRaiz);
        runner.executar("buscaProfundidade() apenas com a raiz", ArvoreTeste::testarBuscaProfundidadeApenasComRaiz);
        runner.executarComTimeout("buscaProfundidade() em arvore com multiplos niveis", 1500,
                ArvoreTeste::testarBuscaProfundidadeEmArvoreMultiplosNiveis);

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
