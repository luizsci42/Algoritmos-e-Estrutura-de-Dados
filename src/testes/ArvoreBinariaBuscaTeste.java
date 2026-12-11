package testes;

import java.lang.reflect.Method;
import estruturas.ArvoreBinariaBusca;

import static testes.TesteUnitario.assertEquals;
import static testes.TesteUnitario.assertNotNull;
import static testes.TesteUnitario.assertNull;
import static testes.TesteUnitario.assertTrue;
import static testes.TesteUnitario.capturarSaida;
import static testes.TesteUnitario.invocarMetodo;

/**
 * Testes unitários para a classe ArvoreBinariaBusca:
 * adicionar(), buscar(), buscarMaior(), buscarMenor(),
 * preOrdem(), inOrdem(), posOrdem() e remover().
 */
public class ArvoreBinariaBuscaTeste {

    private static ArvoreBinariaBusca criarArvoreExemplo() {
        // Mesma arvore usada no metodo main de ArvoreBinariaBusca.java:
        //         45
        //        /  \
        //      39    56
        //           /  \
        //         54    78
        //           \     \
        //            55    80
        ArvoreBinariaBusca arvore = new ArvoreBinariaBusca();
        arvore.adicionar(45);
        arvore.adicionar(39);
        arvore.adicionar(56);
        arvore.adicionar(54);
        arvore.adicionar(78);
        arvore.adicionar(55);
        arvore.adicionar(80);
        return arvore;
    }

    private static Object invocarComNoDuplo(ArvoreBinariaBusca arvore, String nomeMetodo, Object noDuplo) {
        try {
            Class<?> classeNoDuplo = Class.forName("estruturas.NoDuplo");
            Method metodo = ArvoreBinariaBusca.class.getMethod(nomeMetodo, classeNoDuplo);
            return metodo.invoke(arvore, noDuplo);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Falha ao invocar ArvoreBinariaBusca." + nomeMetodo, e);
        }
    }

    public static void testarBuscarEmArvoreVazia() {
        ArvoreBinariaBusca arvore = new ArvoreBinariaBusca();

        assertNull(arvore.buscar(10), "buscar() em arvore vazia deve retornar null");
    }

    public static void testarAdicionarEPercursos() {
        ArvoreBinariaBusca arvore = criarArvoreExemplo();

        String preOrdem = capturarSaida(arvore::preOrdem).trim();
        String inOrdem = capturarSaida(arvore::inOrdem).trim();
        String posOrdem = capturarSaida(arvore::posOrdem).trim();

        assertEquals("45 39 56 54 55 78 80", preOrdem, "Percurso preOrdem incorreto");
        assertEquals("39 45 54 55 56 78 80", inOrdem, "Percurso inOrdem deve retornar valores em ordem crescente");
        assertEquals("39 55 54 80 78 56 45", posOrdem, "Percurso posOrdem incorreto");
    }

    public static void testarBuscarValoresExistentesEInexistente() {
        ArvoreBinariaBusca arvore = criarArvoreExemplo();

        Object noRaiz = arvore.buscar(45);
        Object noFolha = arvore.buscar(55);
        Object noInexistente = arvore.buscar(11);

        assertNotNull(noRaiz, "Raiz (45) deve ser encontrada");
        assertEquals(45, invocarMetodo(noRaiz, "getValor"), "Valor do no encontrado deve ser 45");
        assertNotNull(noFolha, "Valor 55 deve ser encontrado");
        assertEquals(55, invocarMetodo(noFolha, "getValor"), "Valor do no encontrado deve ser 55");
        assertNull(noInexistente, "Valor inexistente (11) deve retornar null");
    }

    public static void testarBuscarMaiorEMenor() {
        ArvoreBinariaBusca arvore = criarArvoreExemplo();
        Object raiz = arvore.buscar(45);

        Object maior = invocarComNoDuplo(arvore, "buscarMaior", raiz);
        Object menor = invocarComNoDuplo(arvore, "buscarMenor", raiz);

        assertNotNull(maior, "buscarMaior() nao deve retornar null em arvore nao vazia");
        assertEquals(80, invocarMetodo(maior, "getValor"), "Maior valor da arvore deve ser 80");
        assertNotNull(menor, "buscarMenor() nao deve retornar null em arvore nao vazia");
        assertEquals(39, invocarMetodo(menor, "getValor"), "Menor valor da arvore deve ser 39");
    }

    public static void testarRemoverEmArvoreVazia() {
        ArvoreBinariaBusca arvore = new ArvoreBinariaBusca();
        String saida = capturarSaida(() -> arvore.remover(10));

        assertTrue(saida.contains("vazia"), "remover() em arvore vazia deve informar que esta vazia");
    }

    public static void testarRemoverFolha() {
        ArvoreBinariaBusca arvore = criarArvoreExemplo();
        capturarSaida(() -> arvore.remover(80));

        assertNull(arvore.buscar(80), "Folha removida (80) nao deve mais ser encontrada");
        assertEquals("39 45 54 55 56 78", capturarSaida(arvore::inOrdem).trim(),
                "Percurso inOrdem apos remover folha 80 deve preservar os demais nos em ordem");
    }

    public static void testarRemoverNoComUmDescendenteADireitaDoPai() {
        // 78 e filho a direita de 56, e possui apenas um filho (80)
        ArvoreBinariaBusca arvore = criarArvoreExemplo();
        capturarSaida(() -> arvore.remover(78));

        assertNull(arvore.buscar(78), "No 78 removido nao deve mais ser encontrado");
        assertNotNull(arvore.buscar(54), "Subarvore esquerda de 56 (no 54) nao pode ser perdida");
        assertNotNull(arvore.buscar(80), "Filho 80 deve permanecer na arvore apos remocao de 78");
        assertEquals("39 45 54 55 56 80", capturarSaida(arvore::inOrdem).trim(),
                "inOrdem apos remover 78 deve manter todos os demais elementos ordenados");
    }

    public static void testarRemoverNoComUmDescendenteAEsquerdaDoPai() {
        // 54 e filho a esquerda de 56, e possui apenas um filho (55)
        ArvoreBinariaBusca arvore = criarArvoreExemplo();
        capturarSaida(() -> arvore.remover(54));

        assertNull(arvore.buscar(54), "No 54 removido nao deve mais ser encontrado");
        assertNotNull(arvore.buscar(55), "Filho 55 deve permanecer na arvore");
        assertEquals("39 45 55 56 78 80", capturarSaida(arvore::inOrdem).trim(),
                "inOrdem apos remover 54 deve manter os demais elementos ordenados");
    }

    public static void testarRemoverNoComDoisDescendentes() {
        // 56 possui dois filhos (54 e 78)
        ArvoreBinariaBusca arvore = criarArvoreExemplo();
        capturarSaida(() -> arvore.remover(80));
        capturarSaida(() -> arvore.remover(54));
        capturarSaida(() -> arvore.remover(56));

        assertNull(arvore.buscar(56), "No 56 removido nao deve mais ser encontrado");
        assertEquals("39 45 55 78", capturarSaida(arvore::inOrdem).trim(),
                "inOrdem apos remover 80, 54 e 56 deve ser '39 45 55 78'");
    }

    public static void testarRemoverValorInexistente() {
        ArvoreBinariaBusca arvore = criarArvoreExemplo();
        capturarSaida(() -> arvore.remover(999));

        assertEquals("39 45 54 55 56 78 80", capturarSaida(arvore::inOrdem).trim(),
                "Remover valor inexistente nao deve alterar a arvore nem lancar excecao");
    }

    public static void testarRemoverRaizUnica() {
        ArvoreBinariaBusca arvore = new ArvoreBinariaBusca();
        arvore.adicionar(10);
        capturarSaida(() -> arvore.remover(10));

        assertNull(arvore.buscar(10), "Apos remover a unica raiz (10), a arvore deve ficar vazia");
        assertEquals("", capturarSaida(arvore::inOrdem).trim(),
                "inOrdem de arvore esvaziada deve ser vazio");
    }

    public static TesteUnitario executarTodos() {
        TesteUnitario runner = new TesteUnitario("ArvoreBinariaBuscaTeste");

        runner.executar("buscar() em arvore vazia", ArvoreBinariaBuscaTeste::testarBuscarEmArvoreVazia);
        runner.executar("adicionar() e percursos preOrdem/inOrdem/posOrdem", ArvoreBinariaBuscaTeste::testarAdicionarEPercursos);
        runner.executar("buscar() valores existentes e inexistente", ArvoreBinariaBuscaTeste::testarBuscarValoresExistentesEInexistente);
        runner.executar("buscarMaior() e buscarMenor()", ArvoreBinariaBuscaTeste::testarBuscarMaiorEMenor);
        runner.executar("remover() em arvore vazia", ArvoreBinariaBuscaTeste::testarRemoverEmArvoreVazia);
        runner.executar("remover() no folha", ArvoreBinariaBuscaTeste::testarRemoverFolha);
        runner.executar("remover() no com 1 descendente (filho esquerdo do pai)", ArvoreBinariaBuscaTeste::testarRemoverNoComUmDescendenteAEsquerdaDoPai);
        runner.executar("remover() no com 1 descendente (filho direito do pai)", ArvoreBinariaBuscaTeste::testarRemoverNoComUmDescendenteADireitaDoPai);
        runner.executar("remover() no com 2 descendentes", ArvoreBinariaBuscaTeste::testarRemoverNoComDoisDescendentes);
        runner.executar("remover() valor inexistente", ArvoreBinariaBuscaTeste::testarRemoverValorInexistente);
        runner.executar("remover() raiz unica", ArvoreBinariaBuscaTeste::testarRemoverRaizUnica);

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
