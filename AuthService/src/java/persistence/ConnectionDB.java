/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistence;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author lion
 */
public class ConnectionDB {
    private static ConnectionDB instance;
    private Connection connection;
    
    private final String URL = "jdbc:postgresql://localhost:5432/auth";
    private final String USER = "postgres";
    private final String PASSWORD = "1605";
    
    private ConnectionDB() {
        try {
            Class.forName("org.postgresql.Driver");
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Conexión establecida con la base de datos.");
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("❌ Error al conectar con la base de datos: " + e.getMessage());
        }
    }
    
    public static ConnectionDB getInstance() {
        if(instance == null) instance = new ConnectionDB();
        return instance;
    }
    
    public Connection getConexion() {
        return connection;
    }
    
    public void closeConexion() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("🔒 Conexión cerrada correctamente.");
            }
        } catch (SQLException e) {
            System.err.println("⚠️ Error al cerrar la conexión: " + e.getMessage());
        }
    }
}
