package com.example.demo;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BankAccountApp {

    // JDBC URL, username, and password
    private static final String URL = java.util.Objects.requireNonNull(System.getenv("DB_URL"), "Set DB_URL");
    private static final String USER = java.util.Objects.requireNonNull(System.getenv("DB_USER"), "Set DB_USER");
    private static final String PASSWORD = java.util.Objects.requireNonNull(System.getenv("DB_PASSWORD"), "Set DB_PASSWORD");

    public static void main(String[] args) {
        // Example usage of the method
        addAccount("Oleg Nik", 1000.50, "checking");
    }

    public static void addAccount(String accountHolderName, double balance, String accountType) {
        String sql = "INSERT INTO accounts (account_holder_name, balance, account_type) VALUES (?, ?, ?)";

        // Establishing a connection to the database
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {

            // Create a PreparedStatement to prevent SQL injection
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                // Set the parameters for the prepared statement
                pstmt.setString(1, accountHolderName);
                pstmt.setDouble(2, balance);
                pstmt.setString(3, accountType);

                // Execute the query
                int rowsAffected = pstmt.executeUpdate();

                if (rowsAffected > 0) {
                    System.out.println("Account successfully added!");
                } else {
                    System.out.println("Failed to add the account.");
                }

            } catch (SQLException e) {
                System.out.println("Error while inserting account: " + e.getMessage());
            }

        } catch (SQLException e) {
            System.out.println("Connection failed: " + e.getMessage());
        }
    }
}
