package main;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        JFrame marco = new JFrame("ola k ase");

        Lienzo lienzo = new Lienzo();
        marco.add(lienzo);

        marco.setSize(800, 800);
        marco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        marco.setLocationRelativeTo(null);
        marco.setVisible(true);

        lienzo.requestFocusInWindow();

    }
}