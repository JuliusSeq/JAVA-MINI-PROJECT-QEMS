package database;

import java.sql.*;
import java.io.*;
import java.util.Properties;

/**
 * Singleton Database Connection Manager
 * Handles MySQL connection pooling and configuration
 */
public class DatabaseConnection {
    private static DatabaseConnection instance;
    private Connection connection;
    private Properties properties;
    
    private String url;
    private String username;
    private String password;
    
    private DatabaseConnection() {
        try {
            loadProperties();
            Class.forName("com.mysql.cj.jdbc.Driver");
            this.connection = DriverManager.getConnection(url, username, password);
            System.out.println("Database connection established successfully!");
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Database connection failed!");
            e.printStackTrace();
        } catch (IOException e) {
            System.err.println("Failed to load database configuration!");
            e.printStackTrace();
        }
    }
    
    private void loadProperties() throws IOException {
        properties = new Properties();
        File configFile = new File("resources/config/database.properties");
        
        if (configFile.exists()) {
            try (FileInputStream fis = new FileInputStream(configFile)) {
                properties.load(fis);
            }
        } else {
            // Default configuration
            properties.setProperty("db.url", "jdbc:mysql://localhost:3306/qems_db?useSSL=false&serverTimezone=UTC");
            properties.setProperty("db.username", "root");
            properties.setProperty("db.password", "");
        }
        
        this.url = properties.getProperty("db.url");
        this.username = properties.getProperty("db.username");
        this.password = properties.getProperty("db.password");
    }
    
    public static DatabaseConnection getInstance() {
        if (instance == null) {
            synchronized (DatabaseConnection.class) {
                if (instance == null) {
                    instance = new DatabaseConnection();
                }
            }
        }
        return instance;
    }
    
    public Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(url, username, password);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return connection;
    }
    
    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Database connection closed.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public boolean testConnection() {
        try {
            return connection != null && !connection.isClosed();
        } catch (SQLException e) {
            return false;
        }
    }
}
