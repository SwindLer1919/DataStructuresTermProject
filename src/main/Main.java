package main;

import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    // Global instance of the main system logic, accessible by all controllers
    public static HospitalSystem hospitalSystem;

    @Override
    public void start(Stage primaryStage) {
        // Initialize the backend system (Generates data using Student ID seed)
        hospitalSystem = new HospitalSystem();

        try {
            // Configuration for the main window
            primaryStage.setTitle("Hospital Management System - 230316070");
            primaryStage.setWidth(800);
            primaryStage.setHeight(600);

            // Show the stage
            primaryStage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}