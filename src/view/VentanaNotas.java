package view;

import java.awt.BorderLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class VentanaNotas extends JFrame {

    private static final long serialVersionUID = 1L;

    private JButton btnIniciar;
    private JTabbedPane tabDocentes;
    private JTable[] tblDocentes = new JTable[5];
    private DefaultTableModel[] modelos = new DefaultTableModel[5];

    public VentanaNotas() {
        setTitle("Práctica 06 - Sincronización de hilos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 650);
        setLocationRelativeTo(null);
        getContentPane().setLayout(new BorderLayout());

        JPanel pnlSuperior = new JPanel();
        btnIniciar = new JButton("Iniciar registro de notas");
        pnlSuperior.add(btnIniciar);
        getContentPane().add(pnlSuperior, BorderLayout.NORTH);

        tabDocentes = new JTabbedPane();
        getContentPane().add(tabDocentes, BorderLayout.CENTER);

        String[] columnas = { "Estudiante", "Nota1", "Nota2", "Nota3", "Nota4", "Nota5",
                "Nota6", "Nota7", "Nota8", "Nota9", "Nota10", "Promedio" };

        for (int i = 0; i < 5; i++) {
            modelos[i] = new DefaultTableModel(columnas, 0) {
                private static final long serialVersionUID = 1L;

                @Override
                public boolean isCellEditable(int fila, int columna) {
                    return false;
                }
            };
            tblDocentes[i] = new JTable(modelos[i]);
            tabDocentes.addTab("Docente " + (i + 1), new JScrollPane(tblDocentes[i]));
        }
    }

    public JButton getBtnIniciar() {
        return btnIniciar;
    }

    public JTable getTblDocente(int indice) {
        return tblDocentes[indice];
    }

    public DefaultTableModel getModelo(int indice) {
        return modelos[indice];
    }
}