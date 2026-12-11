package testes;

import estruturas.Pilha;

import static testes.TesteUnitario.assertEquals;
import static testes.TesteUnitario.assertTrue;
import static testes.TesteUnitario.capturarSaida;

/**
 * Testes unitários para a classe Pilha: push(), pop(), peek() e percorrer().
 */
public class PilhaTeste {

    public static void testarPopEmPilhaVazia() {
        Pilha pilha = new Pilha();
        Object resultado = capturarSaidaRetornando(() -> pilha.pop());

        assertEquals(-1, resultado, "pop() em pilha vazia deve retornar -1");
    }

    public static void testarPeekEmPilhaVazia() {
        Pilha pilha = new Pilha();
        Object topo = pilha.peek();

        assertEquals(-1, topo, "peek() em pilha vazia deve retornar -1 sem lancar excecao");
    }

    public static void testarPushEPeekComUmElemento() {
        Pilha pilha = new Pilha();
        pilha.push(42);

        assertEquals(42, pilha.peek(), "peek() deve retornar o unico elemento inserido");
    }

    public static void testarPushEPopOrdemLIFO() {
        Pilha pilha = new Pilha();
        pilha.push(10);
        pilha.push(20);
        pilha.push(30);

        assertEquals(30, pilha.peek(), "Topo da pilha deve ser o ultimo elemento inserido (30)");
        assertEquals(30, pilha.pop(), "Primeiro pop() deve remover e retornar 30");
        assertEquals(20, pilha.pop(), "Segundo pop() deve remover e retornar 20");
        assertEquals(10, pilha.pop(), "Terceiro pop() deve remover e retornar 10");
        assertEquals(-1, capturarSaidaRetornando(() -> pilha.pop()),
                "Quarto pop() em pilha ja esvaziada deve retornar -1");
    }

    public static void testarPercorrerComUmElemento() {
        Pilha pilha = new Pilha();
        pilha.push("A");

        String saida = capturarSaida(pilha::percorrer);

        assertTrue(saida.contains("A"), "Saida de percorrer() deve conter o elemento 'A'");
        assertTrue(saida.contains("Fim"), "Saida de percorrer() deve chegar ao 'Fim'");
    }

    public static void testarPercorrerComMultiplosElementos() {
        Pilha pilha = new Pilha();
        pilha.push(2);
        pilha.push(3);
        pilha.push(5);

        String saida = capturarSaida(pilha::percorrer);

        int idx5 = saida.indexOf("5");
        int idx3 = saida.indexOf("3");
        int idx2 = saida.indexOf("2");
        assertTrue(idx5 >= 0 && idx3 > idx5 && idx2 > idx3,
                "percorrer() deve listar os elementos do topo para a base: 5, 3, 2");
        assertTrue(saida.contains("Fim"), "percorrer() deve encerrar imprimindo 'Fim'");
    }

    private static Object capturarSaidaRetornando(java.util.function.Supplier<Object> acao) {
        final Object[] retorno = new Object[1];
        capturarSaida(() -> retorno[0] = acao.get());
        return retorno[0];
    }

    public static TesteUnitario executarTodos() {
        TesteUnitario runner = new TesteUnitario("PilhaTeste");

        runner.executar("pop() em pilha vazia", PilhaTeste::testarPopEmPilhaVazia);
        runner.executar("peek() em pilha vazia", PilhaTeste::testarPeekEmPilhaVazia);
        runner.executar("push() e peek() com um elemento", PilhaTeste::testarPushEPeekComUmElemento);
        runner.executar("push() e pop() respeitando ordem LIFO", PilhaTeste::testarPushEPopOrdemLIFO);
        runner.executar("percorrer() com um elemento", PilhaTeste::testarPercorrerComUmElemento);
        runner.executarComTimeout("percorrer() com multiplos elementos", 1500, PilhaTeste::testarPercorrerComMultiplosElementos);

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
