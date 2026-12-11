package testes;

import estruturas.DiGrafo;
import estruturas.Grafo;

import static testes.TesteUnitario.assertEquals;
import static testes.TesteUnitario.assertTrue;

/**
 * Testes unitários para a classe DiGrafo:
 * herança de Grafo, estado inicial e método fechoTransitivo().
 */
public class DiGrafoTeste {

    public static void testarHerancaEEstadoInicial() {
        DiGrafo digrafo = new DiGrafo();

        assertTrue(digrafo instanceof Grafo, "DiGrafo deve ser uma subclasse de Grafo");
        assertEquals(0, digrafo.getTamanho(), "DiGrafo recem-criado deve ter tamanho 0");
    }

    public static void testarFechoTransitivo() {
        DiGrafo digrafo = new DiGrafo();

        assertTrue(digrafo.fechoTransitivo(), "fechoTransitivo() deve retornar true na implementacao atual");
    }

    public static TesteUnitario executarTodos() {
        TesteUnitario runner = new TesteUnitario("DiGrafoTeste");

        runner.executar("Heranca de Grafo e estado inicial", DiGrafoTeste::testarHerancaEEstadoInicial);
        runner.executar("fechoTransitivo()", DiGrafoTeste::testarFechoTransitivo);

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
