package com.example.demo;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


import java.io.IOException;
import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        // Load FXML or create main layout
        Button popupButton = new Button("Open Popup");

        // Set the action to open the popup when clicked
        popupButton.setOnAction(e -> {
            PopUpWindow popup = new PopUpWindow();
            popup.show(); // Show the popup window
        });

        VBox layout = new VBox(10, popupButton); // Add the button to the layout
        Scene scene = new Scene(layout, 320, 240);

        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();

        String url = java.util.Objects.requireNonNull(System.getenv("DB_URL"), "Set DB_URL");
        String dbUser = java.util.Objects.requireNonNull(System.getenv("DB_USER"), "Set DB_USER");
        String dbPassword = java.util.Objects.requireNonNull(System.getenv("DB_PASSWORD"), "Set DB_PASSWORD");

        try {
            // Establish connection
            Connection conn = DriverManager.getConnection(url, dbUser, dbPassword);
            System.out.println("Connected to the database successfully!");
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}


