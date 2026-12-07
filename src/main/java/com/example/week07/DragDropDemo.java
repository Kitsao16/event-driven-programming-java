package com.example.week07;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class DragDropDemo extends Application {

    @Override
    public void start(Stage primaryStage) {
        Label itemToDrag = new Label("Drag Me");
        itemToDrag.setStyle("-fx-background-color: #f39c12; -fx-padding: 10; -fx-font-size: 16px; -fx-text-fill: white;");

        Rectangle dropZone = new Rectangle(220, 110);
        dropZone.setFill(Color.LIGHTGRAY);
        dropZone.setStroke(Color.GRAY);
        dropZone.setStrokeWidth(2);

        Label dropLabel = new Label("Drop Here!");

        VBox dropContainer = new VBox(10, dropZone, dropLabel);
        dropContainer.setStyle("-fx-alignment: center;");

        itemToDrag.setOnDragDetected(event -> {
            Dragboard dragboard = itemToDrag.startDragAndDrop(TransferMode.MOVE);
            ClipboardContent content = new ClipboardContent();
            content.putString(itemToDrag.getText());
            dragboard.setContent(content);
            event.consume();
        });

        dropContainer.setOnDragOver(event -> {
            if (event.getGestureSource() != dropContainer && event.getDragboard().hasString()) {
                event.acceptTransferModes(TransferMode.MOVE);
            }
            event.consume();
        });

        dropContainer.setOnDragDropped(event -> {
            Dragboard dragboard = event.getDragboard();
            boolean success = false;
            if (dragboard.hasString()) {
                dropLabel.setText("Dropped: " + dragboard.getString());
                dropZone.setFill(Color.LIGHTGREEN);
                success = true;
            }
            event.setDropCompleted(success);
            event.consume();
        });

        dropContainer.setOnDragExited(event -> {
            if (!dropLabel.getText().startsWith("Dropped:")) {
                dropZone.setFill(Color.LIGHTGRAY);
            }
        });

        VBox root = new VBox(20, itemToDrag, dropContainer);
        root.setStyle("-fx-padding: 20; -fx-alignment: center;");

        Scene scene = new Scene(root, 480, 360);
        primaryStage.setTitle("Week 7 - Activity 3: Drag and Drop");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

