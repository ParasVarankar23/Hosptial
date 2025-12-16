package com.hospitalmanagement.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    static {
        try {
            // Register the Derby driver
            Class.forName("org.apache.derby.jdbc.ClientDriver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load Derby driver");
        }
    }

        private static final String URL = "jdbc:derby://localhost:1527/hms"; // Derby database URL
        private static final String USER = "root"; // Database username
        private static final String PASSWORD = "root"; // Database password

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
