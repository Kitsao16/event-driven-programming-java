package com.example.week06;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label statusLabel;

    @FXML
    private void handleLoginButtonAction() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();

        if (username.isEmpty() || password.isEmpty()) {
            statusLabel.setText("Error: Fields cannot be empty.");
            System.out.println("Error: Fields cannot be empty.");
            return;
        }

        System.out.println("Attempting login for: " + username);
        if ("admin".equals(username) && "password123".equals(password)) {
            statusLabel.setText("Login Successful!");
            System.out.println("Login Successful!");
            usernameField.clear();
            passwordField.clear();
        } else {
            statusLabel.setText("Login Failed!");
            System.out.println("Login Failed!");
        }
    }
}

