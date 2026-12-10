package com.example.clinicaveterinariahuellitas.dao;

import com.example.clinicaveterinariahuellitas.interfaces.ICalculable;
import com.example.clinicaveterinariahuellitas.model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AtencionDAOMySQL implements AtencionDAO{


    @Override
    public List<Atencion> obtenerTodos() {

        List<Atencion> atenciones = new ArrayList<>();

        String sql = """
                SELECT a.*, m.* FROM atencion a
                JOIN mascota m ON a.id_mascota = m.id
                """;

        try(Connection cn = ConexionBD.conectar();
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Mascota mascota = new Mascota(

                        rs.getString("nombre"),
                        rs.getString("especie"),
                        rs.getString("raza"),
                        rs.getInt("edad"),
                        rs.getString("nombre_dueno"),
                        rs.getString("telefono_dueno")
                );

                mascota.setId(rs.getInt("id"));
                int tipo = rs.getInt("tipo_atencion");
                Atencion atencion;

                if (tipo == 1) {
                    atencion = new ConsultaMedica(
                            rs.getString("codigo"),
                            rs.getDate("fecha").toLocalDate(),
                            rs.getString("veterinario"),
                            rs.getString("observaciones"),
                            rs.getString("motivo_consulta"),
                            rs.getString("nivel_urgencia"),
                            mascota
                    );
                }
                else if(tipo == 2) {
                    atencion = new Vacunacion(
                            rs.getString("codigo"),
                            rs.getDate("fecha").toLocalDate(),
                            rs.getString("veterinario"),
                            rs.getString("observaciones"),
                            rs.getString("tipo_vacuna"),
                            rs.getDouble("dosis_ml"),
                            mascota

                    );
                }
                else if (tipo == 3) {
                    atencion = new Peluqueria(
                            rs.getString("tamano_mascota"),
                            rs.getString("estado_pelaje"),
                            rs.getString("codigo"),
                            rs.getDate("fecha").toLocalDate(),
                            rs.getString("veterinario"),
                            rs.getString("observaciones"),
                            mascota
                    );
                }
                else {
                    throw new SQLException("Tipo de atencion no valida");
                }
                atencion.setEstado(rs.getString("estado"));
                atencion.setCostoFinal(rs.getDouble("costo_calculado"));
                atenciones.add(atencion);

            }

        }
        catch (SQLException e) {
            throw new RuntimeException("Error al obtener las atenciones", e);
        }
        return atenciones;
    }

    @Override
    public void insertar(Atencion atencion) {

        String sql = """
            INSERT INTO atencion (
                codigo, tipo_atencion, fecha,
                veterinario, observaciones, estado,
                costo_calculado, id_mascota,
                motivo_consulta, nivel_urgencia,
                tipo_vacuna, dosis_ml,
                tamano_mascota, estado_pelaje
            ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection cn = ConexionBD.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            asignarParametros(ps, atencion);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error al insertar la atencion", e);
        }

    }

    @Override
    public void actualizar(Atencion atencion) {

        String sql = """
            UPDATE atencion SET
                codigo = ?, tipo_atencion = ?, fecha = ?,
                veterinario = ?, observaciones = ?, estado = ?,
                costo_calculado = ?, id_mascota = ?,
                motivo_consulta = ?, nivel_urgencia = ?,
                tipo_vacuna = ?, dosis_ml = ?,
                tamano_mascota = ?, estado_pelaje = ?
            WHERE codigo = ?
            """;

        try (Connection cn = ConexionBD.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            asignarParametros(ps, atencion);
            ps.setString(15, atencion.getCodigo());
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar la atencion", e);
        }

    }

    @Override
    public void eliminar(String codigo) {

        String sql = "DELETE FROM atencion WHERE codigo = ?";

        try (Connection cn = ConexionBD.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, codigo);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar la atencion", e);
        }

    }

    private void asignarParametros(PreparedStatement ps, Atencion atencion)
            throws SQLException {

        ps.setString(1, atencion.getCodigo());
        ps.setDate(3, Date.valueOf(atencion.getFecha()));
        ps.setString(4, atencion.getVeterinario());
        ps.setString(5, atencion.getObservaciones());
        ps.setString(6, atencion.getEstado());
        ps.setDouble(7, atencion.getCostoFinal());
        ps.setInt(8, atencion.getMascota().getId());

        if (atencion instanceof ConsultaMedica consulta) {

            ps.setInt(2, 1);

            ps.setString(9, consulta.getMotivoConsulta());
            ps.setString(10, consulta.getNivelUrgencia());

            ps.setNull(11, Types.VARCHAR);
            ps.setNull(12, Types.DECIMAL);
            ps.setNull(13, Types.VARCHAR);
            ps.setNull(14, Types.VARCHAR);

        } else if (atencion instanceof Vacunacion vacunacion) {

            ps.setInt(2, 2);

            ps.setNull(9, Types.VARCHAR);
            ps.setNull(10, Types.VARCHAR);

            ps.setString(11, vacunacion.getTipoVacuna());
            ps.setDouble(12, vacunacion.getDosisAplicada());

            ps.setNull(13, Types.VARCHAR);
            ps.setNull(14, Types.VARCHAR);

        } else if (atencion instanceof Peluqueria peluqueria) {

            ps.setInt(2, 3);

            ps.setNull(9, Types.VARCHAR);
            ps.setNull(10, Types.VARCHAR);
            ps.setNull(11, Types.VARCHAR);
            ps.setNull(12, Types.DECIMAL);

            ps.setString(13, peluqueria.getTamano());
            ps.setString(14, peluqueria.getEstadoPelaje());

        } else {
            throw new SQLException("Tipo de atencion no valido");
        }
    }

}
