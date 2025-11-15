//package models;
package repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {

    private static Connection conn;

    public static Connection getConnection() {
        try {
            if (conn == null || conn.isClosed()) {
                String url = "jdbc:sqlite:C:/Users/Preethi/Downloads/ALZHIEMERPro (2)-prat/ALZHIEMERPro/ALZHIEMERPro/src/alzheimercare.db";
                //String url = "jdbc:sqlite:src/alzheimercare.db";  database file will be created automatically
                conn = DriverManager.getConnection(url);
               // System.out.println("\n Database connected successfully!");
                createTables(); // ensure tables exist
            }
        } catch (SQLException e) {
            System.out.println(" Database connection failed: " + e.getMessage());
        }
        return conn;
    }

    // Method to create tables if they don’t exist
    private static void createTables() {
        String createUsersTable = "CREATE TABLE IF NOT EXISTS users (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "username TEXT UNIQUE NOT NULL, " +
                "password TEXT NOT NULL, " +
                "fullname TEXT, " +
                "age INTEGER);";

        String createProgressTable = "CREATE TABLE IF NOT EXISTS progress (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "username TEXT NOT NULL, " +
                "score INTEGER DEFAULT 0, " +
                "FOREIGN KEY(username) REFERENCES users(username));";

        try (Statement stmt = conn.createStatement()) {
            stmt.execute(createUsersTable);
            stmt.execute(createProgressTable);
           // System.out.println(" Tables verified/created successfully!");
        } catch (SQLException e) {
            System.out.println(" Error creating tables: " + e.getMessage());
        }
    }
    public static void closeConnection() {
    try {
        if (conn != null && !conn.isClosed()) {
            conn.close();
            System.out.println("Database connection closed safely.");
        }
    } catch (SQLException e) {
        System.out.println("Error closing database: " + e.getMessage());
    }
}

}

