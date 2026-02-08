package org.example.dao;

import org.example.config.DatabaseConfig;
import org.example.model.entities.HojaVida;
import org.example.model.interfaces.Persistible;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class HojaVidaDAO {

    private final DatabaseConfig databaseConfig;

    public HojaVidaDAO() {
        this.databaseConfig = DatabaseConfig.getInstance();
    }

    public void guardarHojaVida(HojaVida hv) throws SQLException {

        String sql = "INSERT INTO hoja_vida " +
                "(nombre, cedula, fecha_nacimiento, estado_civil, ciudad, nivel_estudios, titulo, carrera, sobre_mi, habilidades) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = databaseConfig.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, hv.getNombre());
            ps.setString(2, hv.getCedula());
            ps.setString(3, hv.getFechaNacimiento());
            ps.setString(4, hv.getEstadoCivil());
            ps.setString(5, hv.getCiudad());
            ps.setString(6, hv.getNivelEstudios());
            ps.setString(7, hv.getTitulo());
            ps.setString(8, hv.getCarrera());
            ps.setString(9, hv.getSobreMi());
            ps.setString(10, hv.getHabilidades());

            ps.executeUpdate();

            System.out.println("Hoja de vida guardada correctamente");
        }
    }
}
