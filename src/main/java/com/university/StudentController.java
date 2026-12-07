package com.university;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class StudentController {

    @FXML
    private TextField regField;

    @FXML
    private TextField firstNameField;

    @FXML
    private TextField lastNameField;

    @FXML
    private TableView<Student> studentTable;

    @FXML
    private TableColumn<Student, String> colReg;

    @FXML
    private TableColumn<Student, String> colFirst;

    @FXML
    private TableColumn<Student, String> colLast;

    @FXML
    private Label statusLabel;

    @FXML
    private Button saveButton;

    private final ObservableList<Student> studentList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colReg.setCellValueFactory(cellData -> cellData.getValue().regNumberProperty());
        colFirst.setCellValueFactory(cellData -> cellData.getValue().firstNameProperty());
        colLast.setCellValueFactory(cellData -> cellData.getValue().lastNameProperty());

        studentTable.setItems(studentList);

        saveButton.disableProperty().bind(
                regField.textProperty().isEmpty()
                        .or(firstNameField.textProperty().isEmpty())
                        .or(lastNameField.textProperty().isEmpty())
        );

        loadStudents();
    }

    @FXML
    private void handleSaveStudent() {
        String reg = regField.getText().trim();
        String first = firstNameField.getText().trim();
        String last = lastNameField.getText().trim();
        String generatedEmail = reg.toLowerCase() + "@campus.local";

        statusLabel.setText("Saving student...");

        Task<Void> saveTask = new Task<>() {
            @Override
            protected Void call() throws Exception {
                String insertSql = "INSERT INTO students (registration_number, first_name, last_name, email) VALUES (?, ?, ?, ?)";
                try (Connection conn = DatabaseUtil.getConnection();
                     PreparedStatement stmt = conn.prepareStatement(insertSql)) {

                    stmt.setString(1, reg);
                    stmt.setString(2, first);
                    stmt.setString(3, last);
                    stmt.setString(4, generatedEmail);
                    stmt.executeUpdate();
                }
                return null;
            }
        };

        saveTask.setOnSucceeded(event -> {
            statusLabel.setText("Student saved successfully.");
            regField.clear();
            firstNameField.clear();
            lastNameField.clear();
            loadStudents();
        });

        saveTask.setOnFailed(event -> {
            Throwable ex = saveTask.getException();
            statusLabel.setText("Save failed: " + (ex == null ? "unknown error" : ex.getMessage()));
        });

        Thread worker = new Thread(saveTask, "week10-save-student");
        worker.setDaemon(true);
        worker.start();
    }

    private void loadStudents() {
        statusLabel.setText("Loading students...");

        LoadStudentsTask task = new LoadStudentsTask();

        task.setOnSucceeded(event -> {
            studentList.setAll(task.getValue());
            statusLabel.setText("Students loaded: " + studentList.size());
        });

        task.setOnFailed(event -> {
            Throwable ex = task.getException();
            statusLabel.setText("Load failed: " + (ex == null ? "unknown error" : ex.getMessage()));
        });

        Thread worker = new Thread(task, "week10-load-students");
        worker.setDaemon(true);
        worker.start();
    }
}

