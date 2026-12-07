package com.example.week07;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class EventPropagationDemo extends Application {

    @Override
    public void start(Stage primaryStage) {
        Label logLabel = new Label("Click the button and check console output...");
        Button btn = new Button("Click Me!");

        VBox root = new VBox(20, logLabel, btn);
        root.setStyle("-fx-padding: 20; -fx-alignment: center;");

        root.addEventFilter(MouseEvent.MOUSE_CLICKED, event -> {
            System.out.println("1. [FILTER] Root intercepted the click!");
        });

        btn.addEventHandler(MouseEvent.MOUSE_CLICKED, event -> {
            System.out.println("2. [HANDLER] Button was clicked!");
            logLabel.setText("Button handler executed.");
        });

        root.addEventHandler(MouseEvent.MOUSE_CLICKED, event -> {
            System.out.println("3. [HANDLER] Root saw the click bubbling up!");
        });

        Scene scene = new Scene(root, 430, 220);
        primaryStage.setTitle("Week 7 - Activity 1: Filters vs Handlers");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

