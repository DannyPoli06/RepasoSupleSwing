package org.example;

import org.example.config.DatabaseConfig;
import org.example.view.FrmHojaVida;

import javax.swing.*;
import java.sql.Connection;


public class Main {
    public static void main(String[] args) {
        // Asegura que la interfaz se ejecute en el hilo de eventos de Swing
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // Crear y mostrar la ventana de la Hoja de Vida
                FrmHojaVida frm = new FrmHojaVida();
                frm.setVisible(true);
            }
        });
    }
}