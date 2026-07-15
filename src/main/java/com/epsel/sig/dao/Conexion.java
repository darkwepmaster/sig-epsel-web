package com.epsel.sig.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static final String URL = System.getenv().getOrDefault(
            "SGID_DB_URL",
            "jdbc:mysql://localhost:3306/BD_SGID_EPSEL?useSSL=false&serverTimezone=America/Lima"
    );
    private static final String USER = System.getenv().getOrDefault("SGID_DB_USER", "root");
    private static final String PASSWORD = System.getenv().getOrDefault("SGID_DB_PASSWORD", "root");

    public static Connection getConexion() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conexion = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conexion exitosa con la base de datos.");
            return conexion;
        } catch (ClassNotFoundException e) {
            System.out.println("No se encontro el Driver de MySQL. La demo usara datos en memoria.");
        } catch (SQLException e) {
            System.out.println("No se pudo conectar a MySQL. La demo usara datos en memoria.");
        }
        return null;
    }

    public static void cerrarConexion(Connection conexion) {
        if (conexion == null) {
            return;
        }
        try {
            conexion.close();
            System.out.println("Conexion cerrada correctamente.");
        } catch (SQLException e) {
            System.out.println("Error al cerrar la conexion.");
        }
    }
}
