package controller;

import model.estrutura.grafo.GrafoMatriz;
import controller.MenorCaminho;

public class GrafoMatrizController {
    public GrafoMatrizController() {
        super();
    }

    public String teste1() throws Exception {
        String[] routers = new String[] { "A", "B", "C", "D" };
        GrafoMatriz<String> g = new GrafoMatriz<>(routers);
        MenorCaminho<String> menor = new MenorCaminho<>();

        g.link("A", "B");
        g.link("A", "D");
        g.link("B", "C");
        g.link("C", "D");

        return menor.procurar("A", "C", g).toString();
    }

    public String teste2() throws Exception {
        String[] routers = new String[] { "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O" };
        GrafoMatriz<String> g = new GrafoMatriz<>(routers);

        g.link("A", "B");
        g.link("A", "D");
        g.link("A", "F");
        g.link("B", "C");
        g.link("C", "I");
        g.link("C", "J");
        g.link("D", "G");
        g.link("D", "H");
        g.link("D", "I");
        g.link("E", "H");
        g.link("E", "J");
        g.link("F", "H");
        g.link("F", "K");
        g.link("G", "L");
        g.link("H", "O");
        g.link("I", "J");
        g.link("J", "N");
        g.link("K", "L");
        g.link("L", "M");
        g.link("M", "N");
        g.link("N", "O");

        return g.toString();
    }
}