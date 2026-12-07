package com.example.week06;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Activity2LayoutDemo extends Application {

    @Override
    public void start(Stage primaryStage) {
        HBox topBar = new HBox(10);
        topBar.setPadding(new Insets(10));
        topBar.setAlignment(Pos.CENTER);
        topBar.setStyle("-fx-background-color: #333;");

        Label title = new Label("App Header");
        title.setStyle("-fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold;");
        topBar.getChildren().add(title);

        VBox sidebar = new VBox(10);
        sidebar.setPadding(new Insets(10));
        sidebar.setPrefWidth(160);
        sidebar.setStyle("-fx-background-color: #ddd;");
        sidebar.getChildren().addAll(
                new Button("Home"),
                new Button("Profile"),
                new Button("Settings")
        );

        GridPane content = new GridPane();
        content.setPadding(new Insets(12));
        content.setHgap(10);
        content.setVgap(10);
        content.setAlignment(Pos.CENTER);
        content.add(new Label("A1"), 0, 0);
        content.add(new Label("A2"), 1, 0);
        content.add(new Label("B1"), 0, 1);
        content.add(new Label("B2"), 1, 1);
        content.setStyle("-fx-background-color: #f7f7f7;");

        BorderPane root = new BorderPane();
        root.setTop(topBar);
        root.setLeft(sidebar);
        root.setCenter(content);

        Scene scene = new Scene(root, 640, 380);
        primaryStage.setTitle("Week 6 - Activity 2: Layout Demo");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

