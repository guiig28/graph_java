package model.estrutura.grafo;

import java.util.*;

public class GrafoMatriz<T> {
    private int[][] matriz;
    private T[] labels;
    private Map<T, Integer> indice;

    public GrafoMatriz(T[] labels) {
        this.labels = labels;
        this.matriz = new int[labels.length][labels.length];
        this.indice = new HashMap<T, Integer>();

        for (int i = 0; i < labels.length; i++)
            this.indice.put(labels[i], i);
    }

    public void link(T label1, T label2) {
        int i = this.indice.get(label1);
        int j = this.indice.get(label2);
        this.matriz[i][j] = 1;
        this.matriz[j][i] = 1;
    }

    public int[][] getGrafo() {
        return this.matriz;
    }

    public T[] getLabel() {
        return this.labels;
    }

    public int getIndice(T elemento) {
        Integer i = this.indice.get(elemento);
        if (i != null)
            return i;
        return -1;
    }
}