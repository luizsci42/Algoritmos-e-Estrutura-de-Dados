package testes;

import estruturas.ListaDuplamenteEncandeada;

import static testes.TesteUnitario.assertTrue;
import static testes.TesteUnitario.capturarSaida;

/**
 * Testes unitários para a classe ListaDuplamenteEncandeada:
 * adicionar(), percorrerParaFrente() e percorrerParaTras().
 */
public class ListaDuplamenteEncandeadaTeste {

    public static void testarPercorrerListaVaziaNosDoisSentidos() {
        ListaDuplamenteEncandeada lista = new ListaDuplamenteEncandeada();

        String frente = capturarSaida(lista::percorrerParaFrente);
        String tras = capturarSaida(lista::percorrerParaTras);

        assertTrue(frente.contains("fim"), "percorrerParaFrente() em lista vazia deve imprimir 'fim'");
        assertTrue(tras.contains("fim"), "percorrerParaTras() em lista vazia deve imprimir 'fim'");
    }

    public static void testarAdicionarUmElementoEPercorrerNosDoisSentidos() {
        ListaDuplamenteEncandeada lista = new ListaDuplamenteEncandeada();
        lista.adicionar(42);

        String frente = capturarSaida(lista::percorrerParaFrente);
        String tras = capturarSaida(lista::percorrerParaTras);

        assertTrue(frente.contains("42 -> fim"), "percorrerParaFrente() deve exibir '42 -> fim'");
        assertTrue(tras.contains("42 -> fim"), "percorrerParaTras() deve exibir '42 -> fim'");
    }

    public static void testarAdicionarMultiplosElementosEPercorrerNosDoisSentidos() {
        ListaDuplamenteEncandeada lista = new ListaDuplamenteEncandeada();
        lista.adicionar(2);
        lista.adicionar(3);
        lista.adicionar(5);
        lista.adicionar(7);

        String frente = capturarSaida(lista::percorrerParaFrente);
        String tras = capturarSaida(lista::percorrerParaTras);

        assertTrue(frente.contains("2 -> 3 -> 5 -> 7 -> fim"),
                "percorrerParaFrente() deve exibir '2 -> 3 -> 5 -> 7 -> fim'");
        assertTrue(tras.contains("7 -> 5 -> 3 -> 2 -> fim"),
                "percorrerParaTras() deve exibir a ordem inversa '7 -> 5 -> 3 -> 2 -> fim'");
    }

    public static TesteUnitario executarTodos() {
        TesteUnitario runner = new TesteUnitario("ListaDuplamenteEncandeadaTeste");

        runner.executar("percorrerParaFrente() e percorrerParaTras() em lista vazia",
                ListaDuplamenteEncandeadaTeste::testarPercorrerListaVaziaNosDoisSentidos);
        runner.executar("adicionar() um elemento e percorrer nos dois sentidos",
                ListaDuplamenteEncandeadaTeste::testarAdicionarUmElementoEPercorrerNosDoisSentidos);
        runner.executar("adicionar() multiplos elementos e percorrer nos dois sentidos",
                ListaDuplamenteEncandeadaTeste::testarAdicionarMultiplosElementosEPercorrerNosDoisSentidos);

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
