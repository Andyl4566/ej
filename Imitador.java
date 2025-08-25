/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package imitador;

import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.awt.event.*;

public class Imitador extends JFrame {

    private JTextField txtIzq;
    private JRadioButton rbWindowsIzq, rbLinuxIzq;
    private JCheckBox cbProgIzq;
    private JSpinner spinnerIzq;
    private JTextArea areaIzq;

    private JTextField txtDer;
    private JRadioButton rbWindowsDer, rbLinuxDer;
    private JCheckBox cbProgDer;
    private JSpinner spinnerDer;
    private JTextArea areaDer;

    public Imitador() {
        setTitle("Imitador (Espejo)");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panelIzq = new JPanel(new GridLayout(5, 1));

        txtIzq = new JTextField();
        rbWindowsIzq = new JRadioButton("Windows");
        rbLinuxIzq = new JRadioButton("Linux");
        ButtonGroup grupoIzq = new ButtonGroup();
        grupoIzq.add(rbWindowsIzq);
        grupoIzq.add(rbLinuxIzq);
        cbProgIzq = new JCheckBox("Programación");
        spinnerIzq = new JSpinner(new SpinnerNumberModel(0, 0, 100, 1));
        areaIzq = new JTextArea(3, 10);

        panelIzq.setBorder(BorderFactory.createTitledBorder("Editable"));
        panelIzq.add(txtIzq);
        panelIzq.add(rbWindowsIzq);
        panelIzq.add(rbLinuxIzq);
        panelIzq.add(cbProgIzq);
        panelIzq.add(spinnerIzq);
        panelIzq.add(new JScrollPane(areaIzq));

        JPanel panelDer = new JPanel(new GridLayout(5, 1));

        txtDer = new JTextField();
        txtDer.setEditable(false);

        rbWindowsDer = new JRadioButton("Windows");
        rbLinuxDer = new JRadioButton("Linux");
        rbWindowsDer.setEnabled(false);
        rbLinuxDer.setEnabled(false);
        ButtonGroup grupoDer = new ButtonGroup();
        grupoDer.add(rbWindowsDer);
        grupoDer.add(rbLinuxDer);

        cbProgDer = new JCheckBox("Programación");
        cbProgDer.setEnabled(false);

        spinnerDer = new JSpinner(new SpinnerNumberModel(0, 0, 100, 1));
        spinnerDer.setEnabled(false);

        areaDer = new JTextArea(3, 10);
        areaDer.setEditable(false);

        panelDer.setBorder(BorderFactory.createTitledBorder("Reflejo"));
        panelDer.add(txtDer);
        panelDer.add(rbWindowsDer);
        panelDer.add(rbLinuxDer);
        panelDer.add(cbProgDer);
        panelDer.add(spinnerDer);
        panelDer.add(new JScrollPane(areaDer));

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, panelIzq, panelDer);
        splitPane.setDividerLocation(280);
        add(splitPane);

        txtIzq.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { txtDer.setText(txtIzq.getText()); }
            public void removeUpdate(DocumentEvent e) { txtDer.setText(txtIzq.getText()); }
            public void changedUpdate(DocumentEvent e) { txtDer.setText(txtIzq.getText()); }
        });

        rbWindowsIzq.addActionListener(e -> rbWindowsDer.setSelected(true));
        rbLinuxIzq.addActionListener(e -> rbLinuxDer.setSelected(true));

        cbProgIzq.addActionListener(e -> cbProgDer.setSelected(cbProgIzq.isSelected()));

        spinnerIzq.addChangeListener(e -> spinnerDer.setValue(spinnerIzq.getValue()));

        areaIzq.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { areaDer.setText(areaIzq.getText()); }
            public void removeUpdate(DocumentEvent e) { areaDer.setText(areaIzq.getText()); }
            public void changedUpdate(DocumentEvent e) { areaDer.setText(areaIzq.getText()); }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Imitador().setVisible(true));
    }
}

