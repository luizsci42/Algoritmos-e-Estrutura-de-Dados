package testes;

import java.lang.reflect.Method;
import estruturas.ListaEncandeadaCircular;

import static testes.TesteUnitario.assertEquals;
import static testes.TesteUnitario.assertNotNull;
import static testes.TesteUnitario.assertNull;
import static testes.TesteUnitario.assertTrue;
import static testes.TesteUnitario.capturarSaida;
import static testes.TesteUnitario.invocarMetodo;

/**
 * Testes unitários para a classe ListaEncandeadaCircular:
 * construtor, getters/setters, adicionar(), remover() e percorrer().
 */
public class ListaEncandeadaCircularTeste {

    public static void testarCriacaoListaVazia() {
        ListaEncandeadaCircular lista = new ListaEncandeadaCircular();

        assertEquals(0, lista.getNumElementos(), "Lista recem-criada deve ter 0 elementos");
        assertNull(lista.getInicial(), "No inicial de lista vazia deve ser null");
    }

    public static void testarAdicionarUmElementoEVerificarCircularidade() {
        ListaEncandeadaCircular lista = new ListaEncandeadaCircular();
        lista.adicionar("A");

        assertEquals(1, lista.getNumElementos(), "Lista deve ter 1 elemento");
        Object inicial = lista.getInicial();
        assertNotNull(inicial, "No inicial nao deve ser nulo");
        assertEquals("A", invocarMetodo(inicial, "getValor"), "Valor do no inicial deve ser 'A'");
        assertTrue(invocarMetodo(inicial, "getProximo") == inicial,
                "Em lista circular com 1 elemento, o proximo do inicial deve apontar para si mesmo");
    }

    public static void testarAdicionarMultiplosElementosEPercorrer() {
        ListaEncandeadaCircular lista = new ListaEncandeadaCircular();
        lista.adicionar(2);
        lista.adicionar(3);
        lista.adicionar(5);
        lista.adicionar(7);

        assertEquals(4, lista.getNumElementos(), "Lista deve conter 4 elementos");

        String saida = capturarSaida(lista::percorrer);
        assertTrue(saida.contains("2 -> 3 -> 5 -> 7 -> ..."),
                "percorrer() deve listar todos os elementos em ordem circular e encerrar com '...'");
    }

    public static void testarPercorrerListaVazia() {
        ListaEncandeadaCircular lista = new ListaEncandeadaCircular();
        String saida = capturarSaida(lista::percorrer);

        assertNotNull(saida, "percorrer() em lista vazia nao deve lancar NullPointerException");
    }

    public static void testarRemoverElementoIntermediario() {
        ListaEncandeadaCircular lista = new ListaEncandeadaCircular();
        lista.adicionar(10);
        lista.adicionar(20);
        lista.adicionar(30);

        Object noInicial = lista.getInicial();
        Object segundoNo = invocarMetodo(noInicial, "getProximo");
        invocarRemover(lista, segundoNo);

        String saida = capturarSaida(lista::percorrer);
        assertTrue(saida.contains("10 -> 30 -> ...") && !saida.contains("20"),
                "Apos remover o no de valor 20, lista deve conter apenas '10 -> 30 -> ...'");
        assertEquals(2, lista.getNumElementos(),
                "numElementos deve ser decrementado para 2 apos remover um elemento");
    }

    public static void testarRemoverNoInicial() {
        ListaEncandeadaCircular lista = new ListaEncandeadaCircular();
        lista.adicionar(10);
        lista.adicionar(20);
        lista.adicionar(30);

        invocarRemover(lista, lista.getInicial());

        String saida = capturarSaida(lista::percorrer);
        assertTrue(saida.contains("20 -> 30 -> ...") && !saida.contains("10 ->"),
                "Apos remover o no inicial (10), o novo inicial deve ser 20");
    }

    private static void invocarRemover(ListaEncandeadaCircular lista, Object no) {
        try {
            Class<?> classeNo = Class.forName("estruturas.No");
            Method metodoRemover = ListaEncandeadaCircular.class.getMethod("remover", classeNo);
            metodoRemover.invoke(lista, no);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Falha ao invocar ListaEncandeadaCircular.remover(No)", e);
        }
    }

    public static TesteUnitario executarTodos() {
        TesteUnitario runner = new TesteUnitario("ListaEncandeadaCircularTeste");

        runner.executar("Criacao de lista circular vazia", ListaEncandeadaCircularTeste::testarCriacaoListaVazia);
        runner.executar("adicionar() 1 elemento e verificar circularidade", ListaEncandeadaCircularTeste::testarAdicionarUmElementoEVerificarCircularidade);
        runner.executarComTimeout("adicionar() multiplos elementos e percorrer()", 1500, ListaEncandeadaCircularTeste::testarAdicionarMultiplosElementosEPercorrer);
        runner.executar("percorrer() em lista vazia", ListaEncandeadaCircularTeste::testarPercorrerListaVazia);
        runner.executarComTimeout("remover() elemento intermediario", 1500, ListaEncandeadaCircularTeste::testarRemoverElementoIntermediario);
        runner.executarComTimeout("remover() no inicial", 1500, ListaEncandeadaCircularTeste::testarRemoverNoInicial);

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
