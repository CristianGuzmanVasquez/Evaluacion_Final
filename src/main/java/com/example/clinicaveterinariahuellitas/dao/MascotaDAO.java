package com.example.clinicaveterinariahuellitas.dao;

import com.example.clinicaveterinariahuellitas.model.Mascota;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

 public class MascotaDAO {

        public List<Mascota> obtenerTodos() {

            List<Mascota> mascotas = new ArrayList<>();

            String sql = "SELECT * FROM mascota ORDER BY id";

            try (Connection cn = ConexionBD.conectar();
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
                    mascotas.add(mascota);
                }

            } catch (SQLException e) {
                throw new RuntimeException("Error al obtener las mascotas", e);
            }

            return mascotas;
        }

        public void insertar(Mascota mascota) {

            String sql = """
                INSERT INTO mascota (
                    nombre, especie, raza, edad,
                    nombre_dueno, telefono_dueno
                ) VALUES (?, ?, ?, ?, ?, ?)
                """;

            try (Connection cn = ConexionBD.conectar();
                 PreparedStatement ps = cn.prepareStatement(
                         sql, Statement.RETURN_GENERATED_KEYS)) {

                asignarParametros(ps, mascota);
                ps.executeUpdate();

                try (ResultSet rs = ps.getGeneratedKeys()) {

                    if (rs.next()) {
                        mascota.setId(rs.getInt(1));
                    }
                }

            } catch (SQLException e) {
                throw new RuntimeException("Error al insertar la mascota", e);
            }
        }

        public void actualizar(Mascota mascota) {

            String sql = """
                UPDATE mascota SET
                    nombre = ?, especie = ?, raza = ?,
                    edad = ?, nombre_dueno = ?,
                    telefono_dueno = ?
                WHERE id = ?
                """;

            try (Connection cn = ConexionBD.conectar();
                 PreparedStatement ps = cn.prepareStatement(sql)) {

                asignarParametros(ps, mascota);
                ps.setInt(7, mascota.getId());
                ps.executeUpdate();

            } catch (SQLException e) {
                throw new RuntimeException("Error al actualizar la mascota", e);
            }
        }

        public void eliminar(int id) {

            String sql = "DELETE FROM mascota WHERE id = ?";

            try (Connection cn = ConexionBD.conectar();
                 PreparedStatement ps = cn.prepareStatement(sql)) {

                ps.setInt(1, id);
                ps.executeUpdate();

            } catch (SQLException e) {
                throw new RuntimeException("Error al eliminar la mascota", e);
            }
        }

        private void asignarParametros(PreparedStatement ps, Mascota mascota)
                throws SQLException {

            ps.setString(1, mascota.getNombre());
            ps.setString(2, mascota.getEspecie());
            ps.setString(3, mascota.getRaza());
            ps.setInt(4, mascota.getEdad());
            ps.setString(5, mascota.getNombreDueno());
            ps.setString(6, mascota.getTelefonoDueno());
        }

 }

