package com.example.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


import java.io.IOException;

public class DatabaseConfig {

    public static Connection getConnection() {
        String url = java.util.Objects.requireNonNull(System.getenv("DB_URL"), "Set DB_URL");
        String dbUser = java.util.Objects.requireNonNull(System.getenv("DB_USER"), "Set DB_USER");
        String dbPassword = java.util.Objects.requireNonNull(System.getenv("DB_PASSWORD"), "Set DB_PASSWORD");

        try {
            Connection conn = DriverManager.getConnection(url, dbUser, dbPassword);
            return conn;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
