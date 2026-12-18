package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

import model.Docente;
import view.VentanaNotas;

public class ControladorNotas implements ActionListener {

    private VentanaNotas vista;
    private Docente[] docentes;

    public ControladorNotas(VentanaNotas vista) {
        this.vista = vista;
        this.vista.getBtnIniciar().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.getBtnIniciar()) {
            iniciar();
        }
    }

    private void iniciar() {
        vista.getBtnIniciar().setEnabled(false);
        docentes = new Docente[5];
        for (int i = 0; i < docentes.length; i++) {
            docentes[i] = new Docente(i + 1);
        }
        for (Docente d : docentes) {
            d.start();
        }
        Thread coordinador = new Thread(() -> esperarDocentes());
        coordinador.start();
    }

    private void esperarDocentes() {
        try {
            for (Docente d : docentes) {
                d.join();
            }
        } catch (InterruptedException e) {
            return;
        }
        SwingUtilities.invokeLater(() -> llenarTablas());
    }

    private void llenarTablas() {
        for (int i = 0; i < docentes.length; i++) {
            DefaultTableModel modelo = vista.getModelo(i);
            modelo.setRowCount(0);
            double[][] est = docentes[i].getEstudiantes();
            for (int fila = 0; fila < est.length; fila++) {
                Object[] renglon = new Object[12];
                renglon[0] = "estudiante" + (fila + 1);
                for (int nota = 0; nota < 10; nota++) {
                    renglon[nota + 1] = est[fila][nota];
                }
                renglon[11] = est[fila][10];
                modelo.addRow(renglon);
            }
        }
        vista.getBtnIniciar().setEnabled(true);
    }
}