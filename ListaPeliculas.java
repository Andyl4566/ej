/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package listapeliculas;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class ListaPeliculas extends JFrame {

    private JTextField campoTexto;
    private JButton botonAñadir;
    private JComboBox<String> comboPeliculas;

    public ListaPeliculas() {
        setTitle("Peliculas");
        setSize(400, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel etiqueta = new JLabel("Escribe el título de una película");
        campoTexto = new JTextField(15);
        botonAñadir = new JButton("Añadir");
        comboPeliculas = new JComboBox<>();

        JPanel panel = new JPanel(new FlowLayout());
        panel.add(etiqueta);
        panel.add(campoTexto);
        panel.add(botonAñadir);
        panel.add(new JLabel("Peliculas"));
        panel.add(comboPeliculas);

        add(panel);

        botonAñadir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String pelicula = campoTexto.getText().trim();
                if (!pelicula.isEmpty()) {
                    comboPeliculas.addItem(pelicula);
                    campoTexto.setText("");
                } else {
                    JOptionPane.showMessageDialog(ListaPeliculas.this,
                        "Por favor, escribe el nombre de una película.",
                        "...",
                        JOptionPane.WARNING_MESSAGE);
                }
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ListaPeliculas().setVisible(true));
    }
}

