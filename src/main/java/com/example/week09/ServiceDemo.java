package com.example.week09;

import javafx.application.Application;
import javafx.concurrent.Service;
import javafx.concurrent.Task;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ServiceDemo extends Application {

    private static class DataSyncService extends Service<String> {
        @Override
        protected Task<String> createTask() {
            return new Task<>() {
                @Override
                protected String call() throws Exception {
                    for (int i = 0; i <= 10; i++) {
                        if (isCancelled()) {
                            return "Sync cancelled.";
                        }
                        Thread.sleep(500);
                    }
                    return "Data Synced Successfully!";
                }
            };
        }
    }

    @Override
    public void start(Stage primaryStage) {
        Label statusLabel = new Label("Ready");

        ProgressIndicator spinner = new ProgressIndicator();
        spinner.setVisible(false);

        Button syncBtn = new Button("Sync Data");
        Button cancelBtn = new Button("Cancel");
        cancelBtn.setDisable(true);

        DataSyncService service = new DataSyncService();

        syncBtn.setOnAction(event -> {
            service.restart();
            statusLabel.setText("Syncing...");
            spinner.setVisible(true);
            syncBtn.setDisable(true);
            cancelBtn.setDisable(false);
        });

        cancelBtn.setOnAction(event -> {
            service.cancel();
            statusLabel.setText("Sync Cancelled.");
            spinner.setVisible(false);
            syncBtn.setDisable(false);
            cancelBtn.setDisable(true);
        });

        service.setOnSucceeded(event -> {
            statusLabel.setText(service.getValue());
            spinner.setVisible(false);
            syncBtn.setDisable(false);
            cancelBtn.setDisable(true);
        });

        service.setOnFailed(event -> {
            statusLabel.setText("Sync Failed");
            spinner.setVisible(false);
            syncBtn.setDisable(false);
            cancelBtn.setDisable(true);
        });

        HBox buttons = new HBox(10, syncBtn, cancelBtn);
        VBox root = new VBox(20, buttons, spinner, statusLabel);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-alignment: center;");

        Scene scene = new Scene(root, 430, 260);
        primaryStage.setTitle("Week 9 - Activity 4: Service Demo");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

