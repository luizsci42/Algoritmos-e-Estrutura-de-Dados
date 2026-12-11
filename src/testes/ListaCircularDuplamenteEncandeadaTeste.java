package testes;

import estruturas.ListaCircularDuplamenteEncandeada;

import static testes.TesteUnitario.assertNotNull;

/**
 * Testes unitários iniciais para ListaCircularDuplamenteEncandeada.
 * A classe ainda não possui métodos implementados; novos testes podem ser adicionados
 * conforme as operações forem sendo desenvolvidas.
 */
public class ListaCircularDuplamenteEncandeadaTeste {

    public static void testarInstanciacao() {
        ListaCircularDuplamenteEncandeada lista = new ListaCircularDuplamenteEncandeada();
        assertNotNull(lista, "Instancia de ListaCircularDuplamenteEncandeada nao deve ser nula");
    }

    public static TesteUnitario executarTodos() {
        TesteUnitario runner = new TesteUnitario("ListaCircularDuplamenteEncandeadaTeste");

        runner.executar("Instanciacao de ListaCircularDuplamenteEncandeada",
                ListaCircularDuplamenteEncandeadaTeste::testarInstanciacao);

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
