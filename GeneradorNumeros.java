/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package generadornumeros;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class GeneradorNumeros extends JFrame {

    private JSpinner spinner1, spinner2;
    private JTextField campoResultado;
    private JButton botonGenerar;
    private Random random;

    public GeneradorNumeros() {
        setTitle("Generador de números");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        random = new Random();

        JLabel etiqueta1 = new JLabel("Número 1");
        JLabel etiqueta2 = new JLabel("Número 2");
        JLabel etiquetaResultado = new JLabel("Número generado");

        spinner1 = new JSpinner(new SpinnerNumberModel(1, Integer.MIN_VALUE, Integer.MAX_VALUE, 1));
        spinner2 = new JSpinner(new SpinnerNumberModel(10, Integer.MIN_VALUE, Integer.MAX_VALUE, 1));

        campoResultado = new JTextField(10);
        campoResultado.setEditable(false);

        botonGenerar = new JButton("Generar");

        setLayout(new GridLayout(4, 2, 5, 5));
        add(etiqueta1);
        add(spinner1);
        add(etiqueta2);
        add(spinner2);
        add(etiquetaResultado);
        add(campoResultado);
        add(new JLabel()); 
        add(botonGenerar);

        botonGenerar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int num1 = (Integer) spinner1.getValue();
                int num2 = (Integer) spinner2.getValue();

                int min = Math.min(num1, num2);
                int max = Math.max(num1, num2);

                int generado = random.nextInt(max - min + 1) + min;
                campoResultado.setText(String.valueOf(generado));
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GeneradorNumeros().setVisible(true));
    }
}

