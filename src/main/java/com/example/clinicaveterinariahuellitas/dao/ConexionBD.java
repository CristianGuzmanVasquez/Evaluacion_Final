package com.example.clinicaveterinariahuellitas.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLDataException;
import java.sql.SQLException;

public class ConexionBD {
    private static final String URL = "jdbc:mysql://localhost:3306/clinica_huellitas";
    private static final String USER = "root";
    private static final String PASSWORD = "system";

    public static Connection conectar() throws SQLException{
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // para probar la conexion
    public static void main(String[] args){
        try (Connection conn = conectar()) {
            System.out.println("Conexion realizada");
        }catch (SQLException e){
            System.out.println("Error al conectar: " + e.getMessage());
        }
    }
}
