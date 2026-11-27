package view;

import controller.GrafoMatrizController;

public class GrafoMatrizView {
    public static void main(String[] args) {
        try {
            GrafoMatrizController obj = new GrafoMatrizController();
            System.out.println(obj.teste1());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}