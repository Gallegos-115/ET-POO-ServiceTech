package com.etpootechsur.ConexionDB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionTechSur {
    private static final String URL = System.getenv().getOrDefault("DB_URl", "jdbc:oracle:thin:@//localhost:1521/FREEPDB1");
    private static final String USER = System.getenv().getOrDefault("DB_User", "Usuario_Desarrollador_Docker");
    private static final String PASS = System.getenv().getOrDefault("DB_Password", "123456");

    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
 public static void main(String[] args) {
        try (Connection conection = obtenerConexion()) {
            System.out.println("¡CONEXIÓN EXITOSA A ORACLE DATABASE!");
        } catch (SQLException error) {
            System.out.println("Error al conectar con OracleSql: " + error.getMessage());
        }
    }
}
