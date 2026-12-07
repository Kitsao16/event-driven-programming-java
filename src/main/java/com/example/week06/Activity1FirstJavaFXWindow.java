package com.example.week06;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Activity1FirstJavaFXWindow extends Application {

    @Override
    public void start(Stage primaryStage) {
        Label titleLabel = new Label("My First JavaFX App");
        Button clickButton = new Button("Click Me!");

        clickButton.setOnAction(event -> {
            titleLabel.setText("Button was clicked!");
            System.out.println("Button clicked on: " + Thread.currentThread().getName());
        });

        VBox root = new VBox(16, titleLabel, clickButton);
        root.setStyle("-fx-padding: 20; -fx-alignment: center;");

        Scene scene = new Scene(root, 420, 220);
        primaryStage.setTitle("Week 6 - Activity 1: First JavaFX Window");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

