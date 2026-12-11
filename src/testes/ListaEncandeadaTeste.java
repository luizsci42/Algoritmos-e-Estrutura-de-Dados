package testes;

import estruturas.ListaEncandeada;

import static testes.TesteUnitario.assertEquals;
import static testes.TesteUnitario.assertTrue;
import static testes.TesteUnitario.capturarSaida;

/**
 * Testes unitários para a classe ListaEncandeada:
 * adicionar(), percorrer(), buscar(), recuperarElemento() e removerElemento().
 */
public class ListaEncandeadaTeste {

    public static void testarAdicionarERecuperarElemento() {
        ListaEncandeada lista = new ListaEncandeada();
        lista.adicionar(2);
        lista.adicionar(3);
        lista.adicionar(5);
        lista.adicionar("Texto");

        assertEquals(2, lista.recuperarElemento(0), "Elemento na posicao 0 deve ser 2");
        assertEquals(3, lista.recuperarElemento(1), "Elemento na posicao 1 deve ser 3");
        assertEquals(5, lista.recuperarElemento(2), "Elemento na posicao 2 deve ser 5");
        assertEquals("Texto", lista.recuperarElemento(3), "Elemento na posicao 3 deve ser 'Texto'");
    }

    public static void testarBuscarElementoExistenteEInexistente() {
        ListaEncandeada lista = new ListaEncandeada();
        lista.adicionar(10);
        lista.adicionar(20);
        lista.adicionar(30);

        final int[] posicoes = new int[4];
        capturarSaida(() -> {
            posicoes[0] = lista.buscar(10);
            posicoes[1] = lista.buscar(20);
            posicoes[2] = lista.buscar(30);
            posicoes[3] = lista.buscar(99);
        });

        assertEquals(0, posicoes[0], "Posicao de 10 deve ser 0");
        assertEquals(1, posicoes[1], "Posicao de 20 deve ser 1");
        assertEquals(2, posicoes[2], "Posicao de 30 deve ser 2");
        assertEquals(-1, posicoes[3], "Busca por elemento inexistente deve retornar -1");
    }

    public static void testarBuscarPorIgualdadeDeConteudo() {
        ListaEncandeada lista = new ListaEncandeada();
        lista.adicionar(new String("Brabo"));

        final int[] posicao = new int[1];
        capturarSaida(() -> posicao[0] = lista.buscar(new String("Brabo")));

        assertEquals(0, posicao[0], "buscar() deve localizar Strings iguais mesmo em instancias distintas");
    }

    public static void testarPercorrerListaComElementosEVazia() {
        ListaEncandeada vazia = new ListaEncandeada();
        String saidaVazia = capturarSaida(vazia::percorrer);
        assertTrue(saidaVazia.contains("fim"), "percorrer() em lista vazia deve imprimir 'fim'");

        ListaEncandeada lista = new ListaEncandeada();
        lista.adicionar(1);
        lista.adicionar(2);
        lista.adicionar(3);

        String saida = capturarSaida(lista::percorrer);
        assertTrue(saida.contains("1 -> 2 -> 3 -> fim"),
                "percorrer() deve imprimir os elementos em sequencia: '1 -> 2 -> 3 -> fim'");
    }

    public static void testarRemoverElementoDoMeioEDoFim() {
        ListaEncandeada lista = new ListaEncandeada();
        lista.adicionar(10);
        lista.adicionar(20);
        lista.adicionar(30);
        lista.adicionar(40);

        lista.removerElemento(20);
        String saidaAposMeio = capturarSaida(lista::percorrer);
        assertTrue(saidaAposMeio.contains("10 -> 30 -> 40 -> fim"),
                "Apos remover 20 (meio), lista deve ser '10 -> 30 -> 40 -> fim'");

        lista.removerElemento(40);
        String saidaAposFim = capturarSaida(lista::percorrer);
        assertTrue(saidaAposFim.contains("10 -> 30 -> fim"),
                "Apos remover 40 (fim), lista deve ser '10 -> 30 -> fim'");
    }

    public static void testarRemoverPrimeiroElemento() {
        ListaEncandeada lista = new ListaEncandeada();
        lista.adicionar(10);
        lista.adicionar(20);
        lista.adicionar(30);

        lista.removerElemento(10);
        String saida = capturarSaida(lista::percorrer);

        assertTrue(saida.contains("20 -> 30 -> fim") && !saida.contains("10 ->"),
                "Apos remover o primeiro elemento (10), o novo inicio deve ser 20");
    }

    public static void testarRemoverElementoInexistente() {
        ListaEncandeada lista = new ListaEncandeada();
        lista.adicionar(10);
        lista.adicionar(20);

        lista.removerElemento(99);
        String saida = capturarSaida(lista::percorrer);
        assertTrue(saida.contains("10 -> 20 -> fim"),
                "Tentar remover elemento inexistente nao deve alterar a lista nem lancar excecao");
    }

    public static TesteUnitario executarTodos() {
        TesteUnitario runner = new TesteUnitario("ListaEncandeadaTeste");

        runner.executar("adicionar() e recuperarElemento()", ListaEncandeadaTeste::testarAdicionarERecuperarElemento);
        runner.executar("buscar() para elementos existentes e inexistente", ListaEncandeadaTeste::testarBuscarElementoExistenteEInexistente);
        runner.executar("buscar() por igualdade de conteudo (Strings distintas)", ListaEncandeadaTeste::testarBuscarPorIgualdadeDeConteudo);
        runner.executar("percorrer() em lista vazia e populada", ListaEncandeadaTeste::testarPercorrerListaComElementosEVazia);
        runner.executar("removerElemento() do meio e do fim", ListaEncandeadaTeste::testarRemoverElementoDoMeioEDoFim);
        runner.executar("removerElemento() do primeiro elemento", ListaEncandeadaTeste::testarRemoverPrimeiroElemento);
        runner.executar("removerElemento() de elemento inexistente", ListaEncandeadaTeste::testarRemoverElementoInexistente);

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
