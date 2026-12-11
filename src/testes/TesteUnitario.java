package testes;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Classe utilitária leve para execução e verificação de testes unitários em Java puro,
 * sem dependências externas.
 */
public class TesteUnitario {
    private static final int LIMITE_BYTES_SAIDA = 64 * 1024;

    private final String nomeSuite;
    private int totalExecutados = 0;
    private int totalPassaram = 0;
    private int totalFalharam = 0;

    public TesteUnitario(String nomeSuite) {
        this.nomeSuite = nomeSuite;
        System.out.println("=== Suite de Testes: " + nomeSuite + " ===");
    }

    /**
     * Executa um caso de teste isolado, capturando falhas de asserção e exceções inesperadas.
     */
    public void executar(String nomeTeste, Runnable teste) {
        totalExecutados++;
        try {
            teste.run();
            totalPassaram++;
            System.out.println("[PASSOU] " + nomeTeste);
        } catch (AssertionError erro) {
            totalFalharam++;
            System.out.println("[FALHOU] " + nomeTeste);
            System.out.println("         Motivo: " + erro.getMessage());
        } catch (Throwable excecao) {
            totalFalharam++;
            System.out.println("[ERRO]   " + nomeTeste);
            System.out.println("         Excecao inesperada: " + excecao.getClass().getSimpleName()
                    + (excecao.getMessage() != null ? " - " + excecao.getMessage() : ""));
            StackTraceElement origem = obterOrigemNoProjeto(excecao);
            if (origem != null) {
                System.out.println("         Em: " + origem);
            }
        }
    }

    /**
     * Executa um caso de teste com limite de tempo (útil para proteger contra loops infinitos).
     */
    public void executarComTimeout(String nomeTeste, long timeoutMs, Runnable teste) {
        executar(nomeTeste, () -> {
            AtomicReference<Throwable> falha = new AtomicReference<>();
            Thread thread = new Thread(() -> {
                try {
                    teste.run();
                } catch (Throwable t) {
                    falha.set(t);
                }
            }, "teste-" + nomeTeste);
            thread.setDaemon(true);
            thread.start();

            try {
                thread.join(timeoutMs);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new AssertionError("Execucao do teste interrompida");
            }

            if (thread.isAlive()) {
                thread.interrupt();
                throw new AssertionError("Timeout excedido (" + timeoutMs + " ms) - possivel loop infinito");
            }

            Throwable erro = falha.get();
            if (erro != null) {
                if (erro instanceof AssertionError) {
                    throw (AssertionError) erro;
                }
                if (erro instanceof RuntimeException) {
                    throw (RuntimeException) erro;
                }
                if (erro instanceof Error) {
                    throw (Error) erro;
                }
                throw new RuntimeException(erro);
            }
        });
    }

    /**
     * Captura tudo que for escrito em System.out durante a execução da ação.
     * Também interrompe a execução com AssertionError caso a saída ultrapasse um limite
     * de segurança (evitando travamento em loops infinitos com println/print).
     */
    public static String capturarSaida(Runnable acao) {
        PrintStream original = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        OutputStream limitado = new OutputStream() {
            @Override
            public void write(int b) throws IOException {
                verificarLimite(1);
                buffer.write(b);
            }

            @Override
            public void write(byte[] b, int off, int len) throws IOException {
                verificarLimite(len);
                buffer.write(b, off, len);
            }

            private void verificarLimite(int novosBytes) {
                if (Thread.currentThread().isInterrupted()) {
                    throw new AssertionError("Execucao interrompida por timeout");
                }
                if (buffer.size() + novosBytes > LIMITE_BYTES_SAIDA) {
                    throw new AssertionError(
                            "Limite de saida excedido (" + LIMITE_BYTES_SAIDA + " bytes) - possivel loop infinito");
                }
            }
        };

        PrintStream captura = new PrintStream(limitado, true, StandardCharsets.UTF_8);
        System.setOut(captura);
        try {
            acao.run();
        } finally {
            captura.flush();
            System.setOut(original);
        }
        return buffer.toString(StandardCharsets.UTF_8);
    }

    /**
     * Invoca um método sem argumentos por reflexão (útil para inspecionar tipos
     * com visibilidade de pacote como estruturas.No e estruturas.NoDuplo).
     */
    public static Object invocarMetodo(Object alvo, String nomeMetodo) {
        try {
            Method metodo = alvo.getClass().getMethod(nomeMetodo);
            metodo.setAccessible(true);
            return metodo.invoke(alvo);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Falha ao invocar " + nomeMetodo + " em " + alvo.getClass().getName(), e);
        }
    }

    /**
     * Imprime o resumo dos testes executados e retorna true se todos passaram.
     */
    public boolean exibirResumo() {
        System.out.println("--------------------------------------------");
        System.out.printf("Resumo (%s): %d executados | %d passaram | %d falharam%n",
                nomeSuite, totalExecutados, totalPassaram, totalFalharam);
        System.out.println("============================================");
        return totalFalharam == 0;
    }

    public int getTotalExecutados() {
        return totalExecutados;
    }

    public int getTotalPassaram() {
        return totalPassaram;
    }

    public int getTotalFalharam() {
        return totalFalharam;
    }

    private StackTraceElement obterOrigemNoProjeto(Throwable excecao) {
        for (StackTraceElement elemento : excecao.getStackTrace()) {
            String classe = elemento.getClassName();
            if (classe.startsWith("estruturas.")
                    || classe.startsWith("utils.")
                    || classe.startsWith("ordenacao.")
                    || classe.startsWith("busca.")
                    || classe.startsWith("aplicacoes.")
                    || classe.startsWith("testes.")) {
                return elemento;
            }
        }
        StackTraceElement[] trace = excecao.getStackTrace();
        return trace.length > 0 ? trace[0] : null;
    }

    /* Asserções */

    public static void assertTrue(boolean condicao, String mensagem) {
        if (!condicao) {
            throw new AssertionError(mensagem);
        }
    }

    public static void assertFalse(boolean condicao, String mensagem) {
        if (condicao) {
            throw new AssertionError(mensagem);
        }
    }

    public static void assertNotNull(Object objeto, String mensagem) {
        if (objeto == null) {
            throw new AssertionError(mensagem + " (valor obtido: null)");
        }
    }

    public static void assertNull(Object objeto, String mensagem) {
        if (objeto != null) {
            throw new AssertionError(mensagem + " (esperado: null, obtido: " + objeto + ")");
        }
    }

    public static void assertEquals(Object esperado, Object atual, String mensagem) {
        if (!Objects.equals(esperado, atual)) {
            throw new AssertionError(mensagem + " (esperado: " + esperado + ", obtido: " + atual + ")");
        }
    }

    public static void assertEquals(int esperado, int atual, String mensagem) {
        if (esperado != atual) {
            throw new AssertionError(mensagem + " (esperado: " + esperado + ", obtido: " + atual + ")");
        }
    }

    public static void assertMatrizEquals(Object[][] esperada, Object[][] atual, String mensagem) {
        assertNotNull(atual, mensagem + " - matriz retornada e nula");
        assertEquals(esperada.length, atual.length, mensagem + " - numero de linhas divergente");

        for (int i = 0; i < esperada.length; i++) {
            assertNotNull(atual[i], mensagem + " - linha " + i + " e nula");
            assertEquals(esperada[i].length, atual[i].length,
                    mensagem + " - numero de colunas divergente na linha " + i);
            for (int j = 0; j < esperada[i].length; j++) {
                if (!Objects.equals(esperada[i][j], atual[i][j])) {
                    throw new AssertionError(mensagem
                            + " - divergencia na posicao [" + i + "][" + j + "]"
                            + " (esperado: " + esperada[i][j] + ", obtido: " + atual[i][j] + ")");
                }
            }
        }
    }
}
