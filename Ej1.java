/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej1;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class Ej1 extends JFrame {

    private JTextField campoTexto;
    private JButton botonSaludar;

    public Ej1() {
        setTitle("Saludador");
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel etiqueta = new JLabel("Escribe un nombre para saludar:");
        campoTexto = new JTextField(15);
        botonSaludar = new JButton("¡Saludar!");

        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());
        panel.add(etiqueta);
        panel.add(campoTexto);
        panel.add(botonSaludar);

        add(panel);

        botonSaludar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nombre = campoTexto.getText().trim();
                if (!nombre.isEmpty()) {
                    JOptionPane.showMessageDialog(null,
                        "¡Hola " + nombre + "!",
                        "Mensaje",
                        JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(null,
                        "Por favor, escribe un nombre.",
                        "Advertencia",
                        JOptionPane.WARNING_MESSAGE);
                }
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Ej1().setVisible(true);
        });
    }
}
    
