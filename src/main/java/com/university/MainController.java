package com.university;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;

import java.io.IOException;

public class MainController {

    @FXML
    private StackPane centerPane;

    @FXML
    public void initialize() {
        showDashboard();
    }

    @FXML
    private void showDashboard() {
        Label label = new Label("Dashboard\n\nUse the sidebar to open the Students view.");
        label.setStyle("-fx-font-size: 18px; -fx-text-fill: #2c3e50;");
        centerPane.getChildren().setAll(label);
    }

    @FXML
    private void showStudents() {
        try {
            Parent studentView = FXMLLoader.load(getClass().getResource("/com/university/StudentView.fxml"));
            centerPane.getChildren().setAll(studentView);
        } catch (IOException ex) {
            Label error = new Label("Failed to load students view: " + ex.getMessage());
            error.setStyle("-fx-text-fill: #c0392b;");
            centerPane.getChildren().setAll(error);
            ex.printStackTrace();
        }
    }
}

