package org.hospitalqueue;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class HospitalQueueSystem extends Application {

    private static Stage primaryStage;

    @Override
    public void start(Stage stage) {
        primaryStage = stage;
        LoginPage.show(stage); // Start with login page
    }

    // ✅ Show hospital dashboard after login with role
    public static void showHospital(Stage stage, String role) {
        HospitalQueueGUI gui = new HospitalQueueGUI(role); // Pass role to GUI
        Scene scene = new Scene(gui, 800, 600);
        stage.setTitle("Hospital Queue System - " + role); // Show role in title
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
