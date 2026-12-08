package com.etpootechsur.DataBase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionTechSur {
    public static final String URL = System.getenv().getOrDefault("DB_URL", "jdbc:oracle:thin:@//localhost:1521/FREEPDB1");
    public static final String USER = System.getenv().getOrDefault("DB_USER", "Usuario_Desarrollador_Docker");
    public static final String PASSWORD = System.getenv().getOrDefault("DB_PASSWORD", "123456");

    public static Connection obtenerconexion() throws SQLException{
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void main(String[] args) {
        try (Connection conection = obtenerconexion()) {
            System.out.println("Usted se ha conectado correctamente con OracleSql");
        } catch (Exception e) {
            System.err.println("Usted no se ha podido conectar conectar correctamente co OracleSql " + e.getMessage());
        }
    }
}
