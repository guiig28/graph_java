package controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import model.estrutura.grafo.GrafoMatriz;

public class MenorCaminho<T> {
    public List<T> procurar(T origem, T destino, GrafoMatriz<T> grafo) throws Exception {
        int iOrigem = grafo.getIndice(origem);
        int iDestino = grafo.getIndice(destino);

        if (iOrigem < 0 || iDestino < 0) { // verificando se existe os vértices
            throw new Exception("Vértice não encontrado no grafo");
        }

        int[][] matriz = grafo.getGrafo();
        T[] label = grafo.getLabel();
        int length = label.length;

        int[] anterior = new int[length]; // de onde viemos para chegar em cada vértice
        boolean[] visitado = new boolean[length];
        Arrays.fill(anterior, -1);

        Queue<Integer> fila = new LinkedList<>();
        fila.add(iOrigem);
        visitado[iOrigem] = true;

        // Busca em largura (BFS): explora os vizinhos mais próximos primeiro
        while (!fila.isEmpty()) {
            int atual = fila.poll();
            if (atual == iDestino)
                break;

            for (int vizinho = 0; vizinho < length; vizinho++) {
                if (matriz[atual][vizinho] == 1 && !visitado[vizinho]) {
                    visitado[vizinho] = true;
                    anterior[vizinho] = atual;
                    fila.add(vizinho);
                }
            }
        }

        List<T> caminho = new ArrayList<>();

        if (!visitado[iDestino])
            return caminho; // sem caminho

        // Reconstrói o caminho andando de trás para frente
        for (int v = iDestino; v != -1; v = anterior[v])
            caminho.add(0, label[v]);

        return caminho;
    }
}
