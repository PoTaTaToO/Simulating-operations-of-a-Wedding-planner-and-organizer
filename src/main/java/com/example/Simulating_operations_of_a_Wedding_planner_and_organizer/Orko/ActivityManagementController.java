
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko.util.BinaryFileManager;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ActivityManagementController {

    @FXML private TextField activityNameField;
    @FXML private DatePicker activityDatePicker;
    @FXML private TextField activityTimeField;
    @FXML private TextField activityLocationField;
    @FXML private TextField descriptionField;

    @FXML private TableView<Activity> activityTable;
    @FXML private TableColumn<Activity, Integer> activityIdColumn;
    @FXML private TableColumn<Activity, String> activityNameColumn;
    @FXML private TableColumn<Activity, String> activityDateColumn;
    @FXML private TableColumn<Activity, String> activityTimeColumn;
    @FXML private TableColumn<Activity, String> activityLocationColumn;

    @FXML private Label messageLabel;

    private WeddingEvent currentEvent;

    private final ObservableList<Activity> activityList =
            FXCollections.observableArrayList();

    private static final String EVENT_FILE =
            "data/wedding_events.dat";

    @FXML
    public void initialize() {

        activityIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("activityId"));

        activityNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("activityName"));

        activityDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("activityDate"));

        activityTimeColumn.setCellValueFactory(
                new PropertyValueFactory<>("activityTime"));

        activityLocationColumn.setCellValueFactory(
                new PropertyValueFactory<>("activityLocation"));

        activityTable.setItems(activityList);

        activityDatePicker.setValue(LocalDate.now());
    }

    public void setWeddingEvent(WeddingEvent event) {
        currentEvent = event;
        loadActivities();
    }

    @FXML
    public void handleAddActivity() {

        if (currentEvent == null) {
            showMessage("No wedding event selected.");
            return;
        }

        try {
            String name = activityNameField.getText().trim();

            String date = activityDatePicker.getValue() == null
                    ? ""
                    : activityDatePicker.getValue().toString();

            String time = activityTimeField.getText().trim();
            String location = activityLocationField.getText().trim();
            String description = descriptionField.getText().trim();

            if (name.isEmpty() || date.isEmpty()
                    || time.isEmpty() || location.isEmpty()) {

                showMessage("Please fill in all required activity fields.");
                return;
            }

            int activityId = 1;

            for (Activity activity : currentEvent.getActivities()) {
                activityId = Math.max(
                        activityId, activity.getActivityId() + 1);
            }

            Activity activity = new Activity(
                    activityId,
                    name,
                    date,
                    time,
                    location,
                    description
            );

            if (!activity.validateActivity()) {
                showMessage("Invalid activity details. Check date and time.");
                return;
            }

            currentEvent.addActivity(activity);

            saveCurrentEvent();

            clearFields();
            loadActivities();

            showMessage("Activity added and saved successfully.");

        } catch (Exception e) {
            showMessage("Could not add activity: " + e.getMessage());
        }
    }

    @FXML
    public void handleDeleteActivity() {

        if (currentEvent == null) {
            showMessage("No wedding event selected.");
            return;
        }

        Activity selected =
                activityTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showMessage("Please select an activity to delete.");
            return;
        }

        try {
            // Fixed: Passing Activity object instead of int
            currentEvent.removeActivity(selected);

            saveCurrentEvent();
            loadActivities();

            showMessage("Activity deleted successfully.");

        } catch (Exception e) {
            showMessage("Could not delete activity: " + e.getMessage());
        }
    }

    @FXML
    public void handleRefresh() {
        loadActivities();
    }

    private void loadActivities() {

        activityList.clear();

        if (currentEvent != null
                && currentEvent.getActivities() != null) {

            activityList.addAll(currentEvent.getActivities());
        }
    }

    private void saveCurrentEvent() throws Exception {

        File file = new File(EVENT_FILE);
        File parent = file.getParentFile();

        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }

        List<WeddingEvent> events =
                BinaryFileManager.loadList(EVENT_FILE);

        if (events == null) {
            events = new ArrayList<>();
        }

        boolean replaced = false;

        for (int i = 0; i < events.size(); i++) {

            if (events.get(i).getEventId()
                    == currentEvent.getEventId()) {

                events.set(i, currentEvent);
                replaced = true;
                break;
            }
        }

        if (!replaced) {
            events.add(currentEvent);
        }

        BinaryFileManager.saveList(EVENT_FILE, events);
    }

    private void clearFields() {

        activityNameField.clear();
        activityTimeField.clear();
        activityLocationField.clear();
        descriptionField.clear();

        activityDatePicker.setValue(LocalDate.now());
    }

    private void showMessage(String message) {
        messageLabel.setText(message);
    }
}
