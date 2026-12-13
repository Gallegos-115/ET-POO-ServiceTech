package com.etpootechsur.ConexionDB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionTechSur {
    private static final String DB_URL = obtenerUrl();
    private static final String DB_USER = obtenerUsuario();
    private static final String DB_PASSWORD = obtenerPassword();

    private static String obtenerUrl(){
        String envUrl = System.getenv("DB_URl");
        return (envUrl != null && !envUrl.isBlank()) ? envUrl : "jdbc:oracle:thin:@//localhost:1521/FREEPDB1"; 
    }

    private static String obtenerUsuario(){
        String envUser = System.getenv("DB_User");
        return (envUser != null && !envUser.isBlank()) ? envUser : "techsur_dev";
    }

    private static String obtenerPassword(){
        String envPass = System.getenv("DB_PASS");
        return (envPass != null && !envPass.isBlank()) ? envPass : "123456";
    }

    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }
}
