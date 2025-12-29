package main;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    // Global instance for accessing system logic from Controllers
    public static HospitalSystem hospitalSystem;

    @Override
    public void start(Stage primaryStage) {
        // 1. Initialize the backend system (Generates data using Student ID seed)
        hospitalSystem = new HospitalSystem();

        try {
            // 2. Load the FXML UI Layout
            // "Dashboard.fxml" must be in the same directory as Main.java
            FXMLLoader loader = new FXMLLoader(getClass().getResource("Dashboard.fxml"));
            Parent root = loader.load();

            // 3. Setup the Stage (Window)
            primaryStage.setTitle("Hospital Management System - 230316070");
            primaryStage.setScene(new Scene(root));
            primaryStage.setResizable(false); // Pencere boyutu sabit kalsın (tasarım bozulmasın diye)

            // 4. Show the Window
            primaryStage.show();

        } catch (Exception e) {
            System.err.println("Error loading FXML file. Please check if 'Dashboard.fxml' is in the 'src/main' folder.");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}