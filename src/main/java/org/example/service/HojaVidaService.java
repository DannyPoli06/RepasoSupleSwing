package org.example.service;

import org.example.dao.HojaVidaDAO;

public class HojaVidaService {

    private final HojaVidaDAO hojaVidaDAO;

    public HojaVidaService() {
        this.hojaVidaDAO = new HojaVidaDAO();
    }

    public void guardarHojaVida(String nombre, String cedula, String fechaNacimiento, String estadoCivil,
                                String ciudad, String nivelEstudios, String titulo, String carrera,
                                String sobreMi, String habilidades) throws Exception {
        // Validaciones básicas
        if (nombre == null || nombre.isEmpty()) {
            throw new IllegalArgumentException("El nombre es obligatorio.");
        }
        if (cedula == null || cedula.isEmpty()) {
            throw new IllegalArgumentException("La cédula es obligatoria.");
        }
        if (fechaNacimiento == null || fechaNacimiento.isEmpty()) {
            throw new IllegalArgumentException("La fecha de nacimiento es obligatoria.");
        }
        // Aquí podrías agregar más validaciones según tus necesidades

        // Crear un objeto HojaVida y guardarlo usando el DAO
        org.example.model.entities.HojaVida hv = new org.example.model.entities.HojaVida();
        hv.setNombre(nombre);
        hv.setCedula(cedula);
        hv.setFechaNacimiento(fechaNacimiento);
        hv.setEstadoCivil(estadoCivil);
        hv.setCiudad(ciudad);
        hv.setNivelEstudios(nivelEstudios);
        hv.setTitulo(titulo);
        hv.setCarrera(carrera);
        hv.setSobreMi(sobreMi);
        hv.setHabilidades(habilidades);

        hojaVidaDAO.guardarHojaVida(hv);
    }

}
