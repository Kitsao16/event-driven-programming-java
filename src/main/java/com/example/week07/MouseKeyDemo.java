package com.example.week07;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class MouseKeyDemo extends Application {

    private double x = 250;
    private double y = 180;
    private static final double STEP = 15;

    @Override
    public void start(Stage primaryStage) {
        Pane root = new Pane();
        root.setStyle("-fx-background-color: #f4f4f4;");

        Circle player = new Circle(x, y, 20, Color.BLUE);
        Text mouseCoords = new Text(10, 20, "Mouse Coordinates: X=0, Y=0");
        Text instruction = new Text(10, 42, "Use arrow keys to move the blue circle.");

        root.getChildren().addAll(player, mouseCoords, instruction);

        root.setOnMouseMoved(event -> {
            mouseCoords.setText("Mouse Coordinates: X=" + (int) event.getX() + ", Y=" + (int) event.getY());
        });

        root.setOnMouseClicked(event -> {
            x = event.getX();
            y = event.getY();
            player.setCenterX(x);
            player.setCenterY(y);
        });

        Scene scene = new Scene(root, 520, 360);

        scene.setOnKeyPressed(event -> {
            KeyCode key = event.getCode();
            if (key == KeyCode.UP) {
                y -= STEP;
            } else if (key == KeyCode.DOWN) {
                y += STEP;
            } else if (key == KeyCode.LEFT) {
                x -= STEP;
            } else if (key == KeyCode.RIGHT) {
                x += STEP;
            }

            x = clamp(x, 20, scene.getWidth() - 20);
            y = clamp(y, 20, scene.getHeight() - 20);
            player.setCenterX(x);
            player.setCenterY(y);
        });

        primaryStage.setTitle("Week 7 - Activity 2: Mouse and Key Events");
        primaryStage.setScene(scene);
        primaryStage.show();
        root.requestFocus();
    }

    private double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }

    public static void main(String[] args) {
        launch(args);
    }
}

