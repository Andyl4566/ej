/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package selectorfichero;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.*;
import java.io.File;

public class SelectorFichero extends JFrame {

    private JTextField campoRuta;
    private JButton botonBuscar;

    public SelectorFichero() {
        setTitle("Selector de Ficheros TXT");
        setSize(400, 120);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        campoRuta = new JTextField(20);
        campoRuta.setEditable(false);
        botonBuscar = new JButton("Buscar...");

        JPanel panel = new JPanel(new FlowLayout());
        panel.add(campoRuta);
        panel.add(botonBuscar);

        add(panel);

        botonBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFileChooser fileChooser = new JFileChooser();

                FileNameExtensionFilter filtro = new FileNameExtensionFilter("Archivos de texto (*.txt)", "txt");
                fileChooser.setFileFilter(filtro);

                int opcion = fileChooser.showOpenDialog(SelectorFichero.this);
                if (opcion == JFileChooser.APPROVE_OPTION) {
                    File archivo = fileChooser.getSelectedFile();
                    campoRuta.setText(archivo.getAbsolutePath());
                }
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SelectorFichero().setVisible(true));
    }
}

