package testes;

import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

/**
 * Executa todas as suítes de testes unitários do pacote src.estruturas
 * e exibe um resumo consolidado ao final.
 */
public class ExecutarTodosTestes {

    public static void main(String[] args) {
        List<Supplier<TesteUnitario>> suites = Arrays.asList(
                GrafoTeste::executarTodos,
                DiGrafoTeste::executarTodos,
                PilhaTeste::executarTodos,
                FilaTeste::executarTodos,
                ListaEncandeadaTeste::executarTodos,
                ListaEncandeadaCircularTeste::executarTodos,
                ListaDuplamenteEncandeadaTeste::executarTodos,
                ListaCircularDuplamenteEncandeadaTeste::executarTodos,
                ArvoreTeste::executarTodos,
                ArvoreBinariaTeste::executarTodos,
                ArvoreBinariaBuscaTeste::executarTodos
        );

        int totalExecutados = 0;
        int totalPassaram = 0;
        int totalFalharam = 0;

        for (Supplier<TesteUnitario> suite : suites) {
            TesteUnitario resultado = suite.get();
            totalExecutados += resultado.getTotalExecutados();
            totalPassaram += resultado.getTotalPassaram();
            totalFalharam += resultado.getTotalFalharam();
            System.out.println();
        }

        System.out.println("############################################");
        System.out.printf("RESUMO GERAL: %d executados | %d passaram | %d falharam%n",
                totalExecutados, totalPassaram, totalFalharam);
        System.out.println("############################################");

        if (totalFalharam > 0) {
            System.exit(1);
        }
    }
}
