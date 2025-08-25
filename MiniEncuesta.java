/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package miniencuesta;


import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.awt.event.*;

public class MiniEncuesta extends JFrame {

    private JRadioButton rbWindows, rbLinux, rbMac;
    private JCheckBox cbProgramacion, cbDiseno, cbAdmin;
    private JSlider sliderHoras;
    private JLabel lblValorHoras;
    private JButton btnEnviar;

    public MiniEncuesta() {
        setTitle("Mini Encuesta");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(5, 1));

        JPanel panelSO = new JPanel(new GridLayout(0, 1));
        panelSO.setBorder(BorderFactory.createTitledBorder("Elije un sistema operativo"));

        rbWindows = new JRadioButton("Windows");
        rbLinux = new JRadioButton("Linux");
        rbMac = new JRadioButton("Mac");

        ButtonGroup grupoSO = new ButtonGroup();
        grupoSO.add(rbWindows);
        grupoSO.add(rbLinux);
        grupoSO.add(rbMac);

        panelSO.add(rbWindows);
        panelSO.add(rbLinux);
        panelSO.add(rbMac);

        JPanel panelEsp = new JPanel(new GridLayout(0, 1));
        panelEsp.setBorder(BorderFactory.createTitledBorder("Elije tu especialidad"));

        cbProgramacion = new JCheckBox("Programación");
        cbDiseno = new JCheckBox("Diseño gráfico");
        cbAdmin = new JCheckBox("Administración");

        panelEsp.add(cbProgramacion);
        panelEsp.add(cbDiseno);
        panelEsp.add(cbAdmin);

        JPanel panelHoras = new JPanel(new BorderLayout());
        panelHoras.setBorder(BorderFactory.createTitledBorder("Horas dedicadas en el ordenador"));

        sliderHoras = new JSlider(0, 10, 5);
        sliderHoras.setMajorTickSpacing(1);
        sliderHoras.setPaintTicks(true);
        sliderHoras.setPaintLabels(true);

        lblValorHoras = new JLabel("Horas: 5", JLabel.CENTER);

        sliderHoras.addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                lblValorHoras.setText("Horas: " + sliderHoras.getValue());
            }
        });

        panelHoras.add(sliderHoras, BorderLayout.CENTER);
        panelHoras.add(lblValorHoras, BorderLayout.SOUTH);

        btnEnviar = new JButton("Enviar");
        btnEnviar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                StringBuilder resultado = new StringBuilder("Resultados de la encuesta:\n");

                if (rbWindows.isSelected()) resultado.append("SO: Windows\n");
                else if (rbLinux.isSelected()) resultado.append("SO: Linux\n");
                else if (rbMac.isSelected()) resultado.append("SO: Mac\n");
                else resultado.append("SO: Ninguno seleccionado\n");

                resultado.append("Especialidad: ");
                boolean alguna = false;
                if (cbProgramacion.isSelected()) { resultado.append("Programación "); alguna = true; }
                if (cbDiseno.isSelected()) { resultado.append("Diseño gráfico "); alguna = true; }
                if (cbAdmin.isSelected()) { resultado.append("Administración "); alguna = true; }
                if (!alguna) resultado.append("Ninguna");
                resultado.append("\n");

                resultado.append("Horas dedicadas: ").append(sliderHoras.getValue());

                JOptionPane.showMessageDialog(MiniEncuesta.this, resultado.toString());
            }
        });

        add(panelSO);
        add(panelEsp);
        add(panelHoras);
        add(btnEnviar);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MiniEncuesta().setVisible(true));
    }
}

