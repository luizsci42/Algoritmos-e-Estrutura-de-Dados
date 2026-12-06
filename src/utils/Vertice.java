package utils;

import java.util.List;
import java.util.ArrayList;

public class Vertice {
    private String id;
    // O valor é utilizado em grafos rotulados
    private Object valor;
    private List<Aresta> arestas;
    private List<Vertice> vizinhos;
    private int grau = 0;
    
    /**
     * Permite criar um vértice isolado, sem ligação com outros.
     * @param nome Identificador do vértice.
     */
    public Vertice(String nome) {
        this.id = nome;
    }

    /**
     * Permite criar um vértice isolado, sem ligação com outros.
     * @param nome Identificador do vértice.
     * @param valor O valor armazenado no vértice.
     */
    public Vertice(String nome, Object valor) {
        this.id = nome;
        this.valor = valor;
    }

    public Vertice(Object valor, Aresta aresta) {
        this.valor = valor;
        this.arestas = new ArrayList<>();
        this.arestas.add(aresta); // Por que eu tô adicionando uma aresta sem um vizinho?
        this.grau += 1;
    }

    public void adicionarVizinho(Vertice vertice) {
        Aresta aresta = new Aresta(this, vertice);

        if (arestas == null || vizinhos == null) {
            arestas = new ArrayList<>();
            vizinhos = new ArrayList<>();
        }
        
        arestas.add(aresta);
        vizinhos.add(vertice);
        // O grau deste nó é incrementado
        this.grau += 1;
        // O grau do vértice ao qual este se conecta também é incrementado
        vertice.setGrau();
        // O vértice ao qual se conecta também ganha uma nova aresta
        aresta = new Aresta(vertice, this);
        vertice.adicionarAresta(aresta);
    }

    private void adicionarAresta(Aresta aresta) {
        if (this.arestas == null) {
            this.arestas = new ArrayList<>();
        }
        
        this.arestas.add(aresta);
    }

    public void mostrarArestas() {
        for(Aresta aresta : arestas) {
            System.out.println(aresta);
        }
    }

    @Override
    public String toString() {
        return this.id;
    }

    public String getNome() {
        return id;
    }

    public void setNome(String nome) {
        this.id = nome;
    }

    public Object getValor() {
        return valor;
    }

    public void setValor(Object valor) {
        this.valor = valor;
    }

    public int getGrau() {
        return grau;
    }

    private void setGrau() {
        this.grau += 1;
    }

    public List<Aresta> getArestas() {
        return arestas;
    }

    public List<Vertice> getVizinhos() {
        return this.vizinhos;
    }
}