package utils;

/**
 * Uma aresta conecta dois Vértices
 */
public class Aresta implements Comparable<Aresta> {
    private Vertice a;
    private final Vertice b;
    private Vertice proximo;
    private Float peso;

    public Aresta(Vertice a, Vertice b) {
        this.a = a;
        this.b = b;
    }

    public Aresta(Vertice a, Vertice b, boolean orientado) {
        this(a, b);

        if (orientado) {
            this.setProximo(b);
        }
    }

    public Aresta(Vertice a, Vertice b, Float peso) {
        this(a, b);
        this.peso = peso;
    }

    public Aresta(Vertice a, Vertice b, Float peso, boolean orientado) {
        this(a, b, orientado);
        this.peso = peso;
    }

    @Override
    public String toString() {
        return "(" + a + ", " + b + ")";
    }

    public Vertice getProximo() {
        return this.proximo;
    }

    public void setProximo(Vertice proximo) {
        this.proximo = proximo;
    }

    public Vertice getA() {
        return this.a;
    }

    public Vertice getB() {
        return this.b;
    }

    public Float getPeso() {
        return this.peso;
    }

    @Override
    public int compareTo(Aresta aresta) {
        return Float.compare(this.peso, aresta.peso);
    }
}