package ordenacao;

import java.util.Arrays;
import java.util.ArrayList;
import utils.Aresta;
import utils.Vertice;

public class Quicksort {
    public ArrayList<Aresta> sort(ArrayList<Aresta> vetor) {
        int tamanho = vetor.size();

        if (tamanho == 0 || tamanho == 1) {
            return vetor;
        }
        else {
            int posicaoPivot = 0;
            Aresta valorPivot = vetor.get(posicaoPivot);
            Aresta valorAtual;
            ArrayList<Aresta> vetorEsquerdo = new ArrayList<Aresta>();
            ArrayList<Aresta> vetorDireito = new ArrayList<Aresta>();

            for (int i = 1; i < tamanho; i++) {
                valorAtual = vetor.get(i);

                if ((valorAtual.compareTo(valorPivot) < 0) || (valorAtual.compareTo(valorPivot) == 0)) {
                    vetorEsquerdo.add(valorAtual);
                }
                else if (valorAtual.compareTo(valorPivot) > 0) {
                    vetorDireito.add(valorAtual);
                }
            }
            ArrayList<Aresta> resultado = new ArrayList<Aresta>();
            resultado.addAll(sort(vetorEsquerdo));
            resultado.add(valorPivot);
            resultado.addAll(sort(vetorDireito));

            return resultado;
        }
    }

    public static void main(String[] args) {
        Vertice a = new Vertice("a", 9);
        Vertice b = new Vertice("b", 6);
        Vertice c = new Vertice("c", 5);
        Vertice d = new Vertice("d", 3);
        Vertice e = new Vertice("e", 1);
        Vertice f = new Vertice("f", 2);
        Vertice g = new Vertice("g", 4);

        Aresta ab = new Aresta(a, b, 1f);
        Aresta ac = new Aresta(a, c, 2f);
        Aresta bd = new Aresta(b, d, 3f);
        Aresta be = new Aresta(b, e, 4f);
        Aresta cf = new Aresta(c, f, 5f);
        Aresta cg = new Aresta(c, g, 6f);

        ArrayList<Aresta> valores = new ArrayList<Aresta>(Arrays.asList(be, cg, cf, ac, ab, bd));
        System.out.println(valores);

        Quicksort ordenar = new Quicksort();
        ArrayList<Aresta> ordenado = ordenar.sort(valores);

        System.out.println(ordenado);
    }
}