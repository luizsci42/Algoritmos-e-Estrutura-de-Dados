package testes;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import estruturas.ArvoreBinaria;

import static testes.TesteUnitario.assertEquals;
import static testes.TesteUnitario.capturarSaida;

/**
 * Testes unitários para a classe ArvoreBinaria:
 * preOrdem(), inOrdem() e posOrdem().
 */
public class ArvoreBinariaTeste {

    private static Object criarNoDuplo(Object valor, Object esquerda, Object direita) {
        try {
            Class<?> classeNoDuplo = Class.forName("estruturas.NoDuplo");
            Constructor<?> construtor = classeNoDuplo.getDeclaredConstructor();
            construtor.setAccessible(true);
            Object no = construtor.newInstance();

            Method setValor = classeNoDuplo.getMethod("setValor", Object.class);
            setValor.setAccessible(true);
            setValor.invoke(no, valor);

            if (esquerda != null) {
                Method setAnterior = classeNoDuplo.getMethod("setAnterior", classeNoDuplo);
                setAnterior.setAccessible(true);
                setAnterior.invoke(no, esquerda);
            }
            if (direita != null) {
                Method setProximo = classeNoDuplo.getMethod("setProximo", classeNoDuplo);
                setProximo.setAccessible(true);
                setProximo.invoke(no, direita);
            }
            return no;
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Falha ao criar estruturas.NoDuplo para teste", e);
        }
    }

    private static String executarPercurso(ArvoreBinaria arvore, String metodoNome, Object raiz) {
        return capturarSaida(() -> {
            try {
                Class<?> classeNoDuplo = Class.forName("estruturas.NoDuplo");
                Method metodo = ArvoreBinaria.class.getMethod(metodoNome, classeNoDuplo);
                metodo.invoke(arvore, raiz);
            } catch (ReflectiveOperationException e) {
                throw new RuntimeException("Falha ao invocar ArvoreBinaria." + metodoNome, e);
            }
        }).trim();
    }

    private static Object criarArvoreExemplo() {
        //        2
        //      /   \
        //     3     5
        //    / \   / \
        //   7  11 13 17
        Object n7 = criarNoDuplo(7, null, null);
        Object n11 = criarNoDuplo(11, null, null);
        Object n13 = criarNoDuplo(13, null, null);
        Object n17 = criarNoDuplo(17, null, null);
        Object n3 = criarNoDuplo(3, n7, n11);
        Object n5 = criarNoDuplo(5, n13, n17);
        return criarNoDuplo(2, n3, n5);
    }

    public static void testarPercursosEmArvoreNula() {
        ArvoreBinaria arvore = new ArvoreBinaria();

        assertEquals("", executarPercurso(arvore, "preOrdem", null), "preOrdem(null) nao deve imprimir nada");
        assertEquals("", executarPercurso(arvore, "inOrdem", null), "inOrdem(null) nao deve imprimir nada");
        assertEquals("", executarPercurso(arvore, "posOrdem", null), "posOrdem(null) nao deve imprimir nada");
    }

    public static void testarPercursosComNoUnico() {
        ArvoreBinaria arvore = new ArvoreBinaria();
        Object raiz = criarNoDuplo(42, null, null);

        assertEquals("42", executarPercurso(arvore, "preOrdem", raiz), "preOrdem com no unico deve ser '42'");
        assertEquals("42", executarPercurso(arvore, "inOrdem", raiz), "inOrdem com no unico deve ser '42'");
        assertEquals("42", executarPercurso(arvore, "posOrdem", raiz), "posOrdem com no unico deve ser '42'");
    }

    public static void testarPreOrdem() {
        ArvoreBinaria arvore = new ArvoreBinaria();
        Object raiz = criarArvoreExemplo();

        assertEquals("2 3 7 11 5 13 17", executarPercurso(arvore, "preOrdem", raiz),
                "preOrdem deve visitar raiz, esquerda, direita");
    }

    public static void testarInOrdem() {
        ArvoreBinaria arvore = new ArvoreBinaria();
        Object raiz = criarArvoreExemplo();

        assertEquals("7 3 11 2 13 5 17", executarPercurso(arvore, "inOrdem", raiz),
                "inOrdem deve visitar esquerda, raiz, direita");
    }

    public static void testarPosOrdem() {
        ArvoreBinaria arvore = new ArvoreBinaria();
        Object raiz = criarArvoreExemplo();

        assertEquals("7 11 3 13 17 5 2", executarPercurso(arvore, "posOrdem", raiz),
                "posOrdem deve visitar esquerda, direita, raiz");
    }

    public static TesteUnitario executarTodos() {
        TesteUnitario runner = new TesteUnitario("ArvoreBinariaTeste");

        runner.executar("Percursos em arvore nula", ArvoreBinariaTeste::testarPercursosEmArvoreNula);
        runner.executar("Percursos com no unico", ArvoreBinariaTeste::testarPercursosComNoUnico);
        runner.executar("preOrdem() em arvore binaria completa", ArvoreBinariaTeste::testarPreOrdem);
        runner.executar("inOrdem() em arvore binaria completa", ArvoreBinariaTeste::testarInOrdem);
        runner.executar("posOrdem() em arvore binaria completa", ArvoreBinariaTeste::testarPosOrdem);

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
