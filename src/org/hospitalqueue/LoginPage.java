package org.hospitalqueue;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LoginPage {

    public static void show(Stage stage) {
        VBox root = new VBox(12);
        root.setAlignment(Pos.CENTER);

        // ✅ Hospital logo
        ImageView logo = new ImageView(new Image(LoginPage.class.getResourceAsStream("/hospital.png")));
        logo.setFitWidth(120);
        logo.setFitHeight(120);

        Label userLabel = new Label("Username:");
        TextField username = new TextField();

        Label passLabel = new Label("Password:");
        PasswordField password = new PasswordField();

        // ✅ Role selection
        Label roleLabel = new Label("Select Role:");
        ComboBox<String> roleBox = new ComboBox<>();
        roleBox.getItems().addAll("Admin", "Doctor", "Reception");
        roleBox.setValue("Admin");

        Button loginBtn = new Button("Login");
        Label message = new Label();

        loginBtn.setOnAction(e -> {
            String user = username.getText();
            String pass = password.getText();
            String role = roleBox.getValue();

            // ✅ simple role-based check
            if ((role.equals("Admin") && user.equals("admin") && pass.equals("admin")) ||
                (role.equals("Doctor") && user.equals("doctor") && pass.equals("doctor")) ||
                (role.equals("Reception") && user.equals("reception") && pass.equals("reception"))) {

                HospitalQueueSystem.showHospital(stage, role); // Pass role
            } else {
                message.setText("Invalid login! Try again.");
            }
        });

        root.getChildren().addAll(logo, userLabel, username, passLabel, password, roleLabel, roleBox, loginBtn, message);
        Scene scene = new Scene(root, 400, 400);
        stage.setTitle("Hospital Login");
        stage.setScene(scene);
        stage.show();
    }
}
