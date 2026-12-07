package com.example.week09;

import javafx.application.Application;
import javafx.concurrent.Task;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ProgressDemo extends Application {

    @Override
    public void start(Stage primaryStage) {
        Label statusLabel = new Label("Ready");
        ProgressBar progressBar = new ProgressBar(0);
        progressBar.setPrefWidth(300);
        Button startButton = new Button("Download File");

        startButton.setOnAction(event -> {
            startButton.setDisable(true);

            Task<Void> downloadTask = new Task<>() {
                @Override
                protected Void call() throws Exception {
                    for (int i = 0; i <= 100; i++) {
                        if (isCancelled()) {
                            updateMessage("Cancelled");
                            break;
                        }
                        Thread.sleep(50);
                        updateProgress(i, 100);
                        updateMessage("Downloading... " + i + "%");
                    }
                    return null;
                }
            };

            progressBar.progressProperty().bind(downloadTask.progressProperty());
            statusLabel.textProperty().bind(downloadTask.messageProperty());

            downloadTask.setOnSucceeded(done -> {
                startButton.setDisable(false);
                statusLabel.textProperty().unbind();
                statusLabel.setText("Download Complete!");
            });

            downloadTask.setOnFailed(failed -> {
                startButton.setDisable(false);
                statusLabel.textProperty().unbind();
                statusLabel.setText("Download Failed");
            });

            Thread worker = new Thread(downloadTask, "week09-progress-demo");
            worker.setDaemon(true);
            worker.start();
        });

        VBox root = new VBox(20, startButton, progressBar, statusLabel);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-alignment: center;");

        Scene scene = new Scene(root, 430, 250);
        primaryStage.setTitle("Week 9 - Activity 3: Live Progress");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

