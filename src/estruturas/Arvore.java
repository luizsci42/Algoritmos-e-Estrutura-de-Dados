package estruturas;

import java.util.List;
import utils.Vertice;

public class Arvore {
    private Vertice raiz;
    
    public Arvore() {
        this.raiz = new Vertice("raiz");
    }

    public void buscaProfundidade() {
        // Garante que a busca sempre vai começar da raiz
        List<Vertice> filhos = this.raiz.getVizinhos();
        buscaProfundidade(raiz, filhos);
    }

    private void buscaProfundidade(Vertice vertice, List<Vertice> filhos) {
        System.out.println(vertice.getNome());
        if (filhos != null) {
            for (Vertice filho : filhos) {
                buscaProfundidade(filho, filho.getVizinhos());                
            }
        }        
    }

    public Vertice getRaiz() {
        return this.raiz;
    }

    public static void main(String[] args) {
        Arvore arvore = new Arvore();
        Vertice a = arvore.getRaiz();
        Vertice b = new Vertice("b");
        Vertice c = new Vertice("c");
        Vertice d = new Vertice("d");
        Vertice e = new Vertice("e");
        Vertice f = new Vertice("f");

        a.adicionarVizinho(b);
        a.adicionarVizinho(c);

        b.adicionarVizinho(d);
        b.adicionarVizinho(e);

        c.adicionarVizinho(f);        

        arvore.buscaProfundidade();
    }
}