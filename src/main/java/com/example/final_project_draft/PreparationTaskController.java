
package com.example.final_project_draft;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;

public class PreparationTaskController {

    @FXML
    private TextField taskNameField;

    @FXML
    private TextField eventNameField;

    @FXML
    private TextField assignedToField;

    @FXML
    private ComboBox<String> statusComboBox;

    @FXML
    private TableView<PreparationTask> taskTable;

    @FXML
    private TableColumn<PreparationTask, String> taskIdColumn;

    @FXML
    private TableColumn<PreparationTask, String> taskNameColumn;

    @FXML
    private TableColumn<PreparationTask, String> eventNameColumn;

    @FXML
    private TableColumn<PreparationTask, String> assignedToColumn;

    @FXML
    private TableColumn<PreparationTask, String> statusColumn;

    private final ObservableList<PreparationTask> taskList =
            FXCollections.observableArrayList();

    private int nextTaskId = 1;

    @FXML
    public void initialize() {

        taskIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("taskId"));

        taskNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("taskName"));

        eventNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("eventName"));

        assignedToColumn.setCellValueFactory(
                new PropertyValueFactory<>("assignedTo"));

        statusColumn.setCellValueFactory(
                new PropertyValueFactory<>("status"));

        statusComboBox.setItems(
                FXCollections.observableArrayList(
                        "Pending",
                        "In Progress",
                        "Completed"
                )
        );

        statusComboBox.setValue("Pending");

        taskTable.setItems(taskList);
    }

    @FXML
    private void handleAddTask() {

        String taskName = taskNameField.getText().trim();
        String eventName = eventNameField.getText().trim();
        String assignedTo = assignedToField.getText().trim();
        String status = statusComboBox.getValue();

        if (taskName.isEmpty()
                || eventName.isEmpty()
                || assignedTo.isEmpty()
                || status == null) {

            showAlert(Alert.AlertType.WARNING,
                    "Missing Information",
                    "Please fill in all task fields.");

            return;
        }

        String taskId = String.format("T%04d", nextTaskId++);

        PreparationTask task = new PreparationTask(
                taskId,
                taskName,
                eventName,
                assignedTo,
                status
        );

        taskList.add(task);

        clearFields();

        showAlert(Alert.AlertType.INFORMATION,
                "Success",
                "Preparation task added successfully.");
    }

    @FXML
    private void handleUpdateStatus() {

        PreparationTask selectedTask =
                taskTable.getSelectionModel().getSelectedItem();

        if (selectedTask == null) {

            showAlert(Alert.AlertType.WARNING,
                    "No Selection",
                    "Please select a task from the table.");

            return;
        }

        String newStatus = statusComboBox.getValue();

        if (newStatus == null) {
            return;
        }

        selectedTask.setStatus(newStatus);

        taskTable.refresh();

        showAlert(Alert.AlertType.INFORMATION,
                "Updated",
                "Task status updated successfully.");
    }

    @FXML
    private void handleClear() {
        clearFields();
    }

    private void clearFields() {

        taskNameField.clear();
        eventNameField.clear();
        assignedToField.clear();
        statusComboBox.setValue("Pending");
    }

    @FXML
    private void handleBackToDashboard() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("cateringManagerDashboard.fxml")
            );

            Parent root = loader.load();

            Stage stage = (Stage) taskTable
                    .getScene()
                    .getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle("Catering Manager Dashboard");
            stage.show();

        } catch (IOException | NullPointerException e) {

            showAlert(Alert.AlertType.ERROR,
                    "Navigation Error",
                    "Unable to open Catering Dashboard.\n"
                            + e.getMessage());
        }
    }

    private void showAlert(Alert.AlertType type,
                           String title,
                           String message) {

        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
