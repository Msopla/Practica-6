package controller;

import javax.swing.SwingUtilities;

import view.VentanaNotas;

public class main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaNotas vista = new VentanaNotas();
            new ControladorNotas(vista);
            vista.setVisible(true);
        });
    }
}