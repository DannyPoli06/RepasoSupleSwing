package org.example.controller;

import org.example.service.HojaVidaService;

public class HojaVidaController {

    private final HojaVidaService hojaVidaService;

    public HojaVidaController() {
        this.hojaVidaService = new HojaVidaService();
    }

    public String guardarHojaVida(String nombre, String cedula, String fechaNacimiento, String estadoCivil,
                             String ciudad, String nivelEstudios, String titulo, String carrera,
                             String sobreMi, String habilidades) {
        try {
            hojaVidaService.guardarHojaVida(nombre, cedula, fechaNacimiento, estadoCivil,
                    ciudad, nivelEstudios, titulo, carrera, sobreMi, habilidades);
            return "Hoja de vida guardada exitosamente.";
        } catch (Exception e) {
            return "Error al guardar la hoja de vida: " + e.getMessage();
        }
    }

}
