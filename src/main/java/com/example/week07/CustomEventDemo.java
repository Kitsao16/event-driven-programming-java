package com.example.week07;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CustomEventDemo extends Application {

    @Override
    public void start(Stage primaryStage) {
        TextField usernameField = new TextField();
        usernameField.setPromptText("Enter username");

        Button loginButton = new Button("Login");
        Label statusLabel = new Label("Waiting for login...");

        VBox root = new VBox(15, usernameField, loginButton, statusLabel);
        root.setStyle("-fx-padding: 20; -fx-alignment: center;");

        root.addEventHandler(LoginSuccessEvent.LOGIN_SUCCESS, event -> {
            statusLabel.setText("Welcome, " + event.getUsername() + "!");
            System.out.println("Custom event received for user: " + event.getUsername());
        });

        loginButton.setOnAction(event -> {
            String username = usernameField.getText().trim();
            if (username.isEmpty()) {
                statusLabel.setText("Please enter a username.");
                return;
            }

            root.fireEvent(new LoginSuccessEvent(username));
            usernameField.clear();
        });

        Scene scene = new Scene(root, 420, 220);
        primaryStage.setTitle("Week 7 - Activity 4: Custom Events");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
