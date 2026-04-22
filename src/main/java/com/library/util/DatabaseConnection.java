package com.library.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/librarydb?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "Nanobotai@2346";  // ← EMPTY OR YOUR PASSWORD
    
    public static Connection getConnection() throws SQLException {
        // MySQL 9.5 + Java 17 - NO Class.forName needed
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
