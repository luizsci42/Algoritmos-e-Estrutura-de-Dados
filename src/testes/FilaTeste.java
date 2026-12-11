package testes;

import estruturas.Fila;

import static testes.TesteUnitario.assertEquals;
import static testes.TesteUnitario.assertTrue;
import static testes.TesteUnitario.capturarSaida;

/**
 * Testes unitários para a classe Fila: inserir(), remover() e peek().
 */
public class FilaTeste {

    public static void testarPeekEmFilaVazia() {
        Fila fila = new Fila();

        assertEquals(-1, fila.peek(), "peek() em fila vazia deve retornar -1");
    }

    public static void testarInserirEPeekMantemPrimeiroElemento() {
        Fila fila = new Fila();
        fila.inserir(10);
        fila.inserir(20);
        fila.inserir(30);

        assertEquals(10, fila.peek(), "peek() deve retornar sempre o primeiro elemento inserido (FIFO)");
    }

    public static void testarRemoverSegueOrdemFIFO() {
        Fila fila = new Fila();
        fila.inserir("primeiro");
        fila.inserir("segundo");
        fila.inserir("terceiro");

        String saida1 = capturarSaida(fila::remover);
        assertTrue(saida1.contains("primeiro"), "Primeira remocao deve retirar 'primeiro'");
        assertEquals("segundo", fila.peek(), "Frente da fila deve passar a ser 'segundo'");

        String saida2 = capturarSaida(fila::remover);
        assertTrue(saida2.contains("segundo"), "Segunda remocao deve retirar 'segundo'");
        assertEquals("terceiro", fila.peek(), "Frente da fila deve passar a ser 'terceiro'");

        String saida3 = capturarSaida(fila::remover);
        assertTrue(saida3.contains("terceiro"), "Terceira remocao deve retirar 'terceiro'");
        assertEquals(-1, fila.peek(), "Apos remover todos os elementos, peek() deve retornar -1");
    }

    public static void testarRemoverEmFilaVazia() {
        Fila fila = new Fila();
        String saida = capturarSaida(fila::remover);

        assertTrue(saida.contains("vazia"), "remover() em fila vazia deve informar que a fila esta vazia");
        assertEquals(-1, fila.peek(), "Fila continua vazia com peek() == -1");
    }

    public static void testarInserirAposEsvaziarFila() {
        Fila fila = new Fila();
        fila.inserir(1);
        fila.inserir(2);
        capturarSaida(() -> {
            fila.remover();
            fila.remover();
        });

        assertEquals(-1, fila.peek(), "Fila deve estar vazia");

        fila.inserir(99);
        assertEquals(99, fila.peek(), "Apos esvaziar e reinserir, peek() deve retornar 99");
    }

    public static TesteUnitario executarTodos() {
        TesteUnitario runner = new TesteUnitario("FilaTeste");

        runner.executar("peek() em fila vazia", FilaTeste::testarPeekEmFilaVazia);
        runner.executar("inserir() e peek() mantendo frente FIFO", FilaTeste::testarInserirEPeekMantemPrimeiroElemento);
        runner.executar("remover() seguindo ordem FIFO", FilaTeste::testarRemoverSegueOrdemFIFO);
        runner.executar("remover() em fila vazia", FilaTeste::testarRemoverEmFilaVazia);
        runner.executar("inserir() apos esvaziar completamente a fila", FilaTeste::testarInserirAposEsvaziarFila);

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
