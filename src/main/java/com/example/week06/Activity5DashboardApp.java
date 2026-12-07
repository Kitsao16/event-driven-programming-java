package com.example.week06;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Activity5DashboardApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        HBox topBar = new HBox();
        topBar.getStyleClass().add("top-bar");
        topBar.setPadding(new Insets(15));

        Label title = new Label("My SaaS Dashboard");
        title.getStyleClass().add("top-title");
        topBar.getChildren().add(title);

        VBox sidebar = new VBox(10);
        sidebar.getStyleClass().add("sidebar");
        sidebar.setPadding(new Insets(15));
        sidebar.setPrefWidth(200);
        sidebar.getChildren().addAll(
                createSidebarButton("Overview"),
                createSidebarButton("Settings"),
                createSidebarButton("Reports"),
                createSidebarButton("Logout")
        );

        HBox cards = new HBox(15);
        cards.setPadding(new Insets(20));
        cards.getChildren().addAll(
                createMetricCard("Users", "1,250", "#3498db"),
                createMetricCard("Revenue", "$18,200", "#2ecc71"),
                createMetricCard("Tickets", "42", "#f39c12")
        );

        BorderPane root = new BorderPane();
        root.setTop(topBar);
        root.setLeft(sidebar);
        root.setCenter(cards);

        Scene scene = new Scene(root, 920, 540);
        scene.getStylesheets().add(getClass().getResource("/com/example/week06/dashboard.css").toExternalForm());

        primaryStage.setTitle("Week 6 - Activity 5: Capstone Dashboard");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private Button createSidebarButton(String text) {
        Button button = new Button(text);
        button.getStyleClass().add("sidebar-button");
        button.setMaxWidth(Double.MAX_VALUE);
        return button;
    }

    private VBox createMetricCard(String labelText, String value, String accentColor) {
        Label label = new Label(labelText);
        label.getStyleClass().add("card-label");

        Label metric = new Label(value);
        metric.getStyleClass().add("card-value");

        Region accent = new Region();
        accent.setPrefHeight(4);
        accent.setStyle("-fx-background-color: " + accentColor + ";");

        VBox card = new VBox(8, accent, label, metric);
        card.getStyleClass().add("metric-card");
        card.setPrefWidth(220);
        HBox.setHgrow(card, Priority.ALWAYS);
        return card;
    }

    public static void main(String[] args) {
        launch(args);
    }
}

