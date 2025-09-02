package org.hospitalqueue;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import java.awt.Toolkit;

public class HospitalQueueGUI extends VBox {

    private ObservableList<Patient> patients = FXCollections.observableArrayList();
    private TableView<Patient> table = new TableView<>();
    private String role;

    public HospitalQueueGUI(String role) {
        this.role = role;

        setPadding(new Insets(15));
        setSpacing(15);
        setAlignment(Pos.TOP_CENTER);

        // ✅ Hospital Logo (centered)
        ImageView logo = new ImageView(new Image(getClass().getResourceAsStream("/hospital.png")));
        logo.setFitWidth(120);
        logo.setFitHeight(120);

        Label welcome = new Label("Welcome, " + role);

        // ✅ Table
        TableColumn<Patient, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getName()));

        TableColumn<Patient, String> typeCol = new TableColumn<>("Type");
        typeCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getType()));

        TableColumn<Patient, String> severityCol = new TableColumn<>("Severity");
        severityCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(
                String.valueOf(data.getValue().getSeverity())
        ));

        table.getColumns().addAll(nameCol, typeCol, severityCol);
        table.setItems(patients);

        // ✅ Input fields
        TextField nameField = new TextField();
        nameField.setPromptText("Patient Name");

        ComboBox<String> typeBox = new ComboBox<>();
        typeBox.getItems().addAll("Normal", "Emergency");
        typeBox.setValue("Normal");

        Spinner<Integer> severitySpinner = new Spinner<>(1, 10, 5);

        Button addBtn = new Button("Add Patient");

        addBtn.setOnAction(e -> {
            String name = nameField.getText();
            String type = typeBox.getValue();
            int severity = severitySpinner.getValue();

            if (!name.isEmpty()) {
                Patient p = new Patient(name, type, severity);
                patients.add(p);

                if (severity > 8) {
                    Toolkit.getDefaultToolkit().beep();
                }
                nameField.clear();
            }
        });

        // ✅ Search
        TextField searchField = new TextField();
        searchField.setPromptText("Search patient...");
        searchField.textProperty().addListener((obs, old, newValue) -> {
            table.setItems(patients.filtered(p -> p.getName().toLowerCase().contains(newValue.toLowerCase())));
        });

        HBox form = new HBox(10, nameField, typeBox, severitySpinner, addBtn);
        form.setAlignment(Pos.CENTER);

        // ✅ Centered layout
        getChildren().addAll(logo, welcome, searchField, table, form);
    }
}
