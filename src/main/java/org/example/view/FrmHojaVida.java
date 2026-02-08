package org.example.view;

import org.example.controller.HojaVidaController;
import org.example.dao.HojaVidaDAO;
import org.example.model.entities.HojaVida;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FrmHojaVida extends JFrame {
    private JPanel panelPrincipal;
    private JTextField textFieldNombres;
    private JTextField textFieldCedula;
    private JTextField textFieldFecha;
    private JTextField textFieldEdad;
    private JTextField textFieldCiudad;
    private JComboBox comboBoxRelacion;
    private JComboBox comboBoxEducacion;
    private JTextField textFieldTitulo;
    private JTextField textFieldEstudiante;
    private JTextPane SobreMiArea;
    private JTextPane HabilidadesArea;
    private JRadioButton SIRadioButton;
    private JRadioButton noAunRadioButton;
    private JButton limpiarButton;
    private JButton buttonGuardar;


    public FrmHojaVida() {
        setContentPane(panelPrincipal);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(500, 800);
        setLocationRelativeTo(null);
        setTitle("Hoje de Vida Practica");


        limpiarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textFieldNombres.setText("");
                textFieldCedula.setText("");
                textFieldFecha.setText("");
                textFieldEdad.setText("");
                textFieldCiudad.setText("");
                comboBoxRelacion.setSelectedIndex(0);
                comboBoxEducacion.setSelectedIndex(0);
                SIRadioButton.setSelected(false);
                noAunRadioButton.setSelected(false);
                textFieldTitulo.setText("");
                textFieldEstudiante.setText("");
                SobreMiArea.setText("");
                HabilidadesArea.setText("");
            }
        });

        buttonGuardar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    validaciones();

                    String nombres = textFieldNombres.getText();
                    String cedula = textFieldCedula.getText();
                    String fechaNacimiento = textFieldFecha.getText();
                    String ciudad = textFieldCiudad.getText();
                    String relacion = (String) comboBoxRelacion.getSelectedItem();
                    String educacion = (String) comboBoxEducacion.getSelectedItem();
                    String titulo = textFieldTitulo.getText();
                    String estudiante = textFieldEstudiante.getText();
                    String sobreMi = SobreMiArea.getText();
                    String habilidades = HabilidadesArea.getText();

                    // Crear el Controller
                    HojaVidaController controller = new HojaVidaController();

                    // Llamar al controller en lugar del DAO
                    String mensaje = controller.guardarHojaVida(
                            nombres, cedula, fechaNacimiento, relacion,
                            ciudad, educacion, titulo, estudiante,
                            sobreMi, habilidades
                    );

                    JOptionPane.showMessageDialog(FrmHojaVida.this, mensaje);

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(FrmHojaVida.this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });


        SIRadioButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textFieldTitulo.setEnabled(true);
                textFieldEstudiante.setEnabled(false);
                textFieldEstudiante.setText("");
            }
        });

        noAunRadioButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textFieldTitulo.setEnabled(false);
                textFieldTitulo.setText("");
                textFieldEstudiante.setEnabled(true);
            }
        });

    }

    private void validaciones () throws Exception {
        if (textFieldNombres.getText().isEmpty()) {
            throw new Exception("El campo de nombres no puede estar vacío.");
        }
        if (textFieldCedula.getText().isEmpty()) {
            throw new Exception("El campo de cédula no puede estar vacío.");
        }
        if (textFieldFecha.getText().isEmpty()) {
            throw new Exception("El campo de fecha de nacimiento no puede estar vacío.");
        }
        if (textFieldEdad.getText().isEmpty()) {
            throw new Exception("El campo de edad no puede estar vacío.");
        }
        if (textFieldCiudad.getText().isEmpty()) {
            throw new Exception("El campo de ciudad no puede estar vacío.");
        }
        if (comboBoxRelacion.getSelectedIndex() == 0) {
            throw new Exception("Debe seleccionar una opción en el campo de relación.");
        }
        if (comboBoxEducacion.getSelectedIndex() == 0) {
            throw new Exception("Debe seleccionar una opción en el campo de educación.");
        }
    }


}
