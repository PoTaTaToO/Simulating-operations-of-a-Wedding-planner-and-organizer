
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko.util.BinaryFileManager;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;

public class ServiceProgressController {

    @FXML
    private TableView<Service> serviceTable;

    @FXML
    private TableColumn<Service, String> serviceNameColumn;

    @FXML
    private TableColumn<Service, Double> serviceCostColumn;

    @FXML
    private TableColumn<Service, String> progressColumn;

    @FXML
    private TableColumn<Service, String> followUpColumn;

    @FXML
    private ComboBox<String> statusComboBox;

    @FXML
    private TextArea followUpNoteArea;

    @FXML
    private Label messageLabel;

    private WeddingEvent currentEvent;

    private final ObservableList<Service> serviceList =
            FXCollections.observableArrayList();

    private static final String EVENT_FILE =
            "data/wedding_events.dat";

    @FXML
    public void initialize() {

        serviceNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("serviceName"));

        serviceCostColumn.setCellValueFactory(
                new PropertyValueFactory<>("serviceCost"));

        progressColumn.setCellValueFactory(
                new PropertyValueFactory<>("progressStatus"));

        followUpColumn.setCellValueFactory(
                new PropertyValueFactory<>("followUpNote"));

        statusComboBox.setItems(
                FXCollections.observableArrayList(
                        "Pending",
                        "Confirmed",
                        "In Progress",
                        "Completed"
                )
        );

        serviceTable.setItems(serviceList);

        serviceTable.getSelectionModel()
                .selectedItemProperty()
                .addListener((observable, oldService, selectedService) -> {

                    if (selectedService != null) {

                        statusComboBox.setValue(
                                selectedService.getProgressStatus());

                        followUpNoteArea.setText(
                                selectedService.getFollowUpNote());
                    }
                });
    }

    // Receive the event selected in Planner Dashboard
    public void setWeddingEvent(WeddingEvent event) {

        if (event == null) {
            showMessage("No wedding event was selected.");
            return;
        }

        currentEvent = event;
        loadServices();
    }

    // Load assigned services
    @FXML
    public void loadServices() {

        serviceList.clear();

        if (currentEvent == null) {
            showMessage("Please select a wedding event first.");
            return;
        }

        for (ServiceProvider provider :
                currentEvent.getServiceProviders()) {

            if (provider instanceof Service) {
                serviceList.add((Service) provider);
            }
        }

        serviceTable.refresh();

        showMessage(
                serviceList.size() + " service(s) loaded.");
    }

    // Update selected service status
    @FXML
    public void handleUpdateProgress() {

        Service selectedService =
                serviceTable.getSelectionModel().getSelectedItem();

        if (selectedService == null) {
            showMessage("Please select a service.");
            return;
        }

        String selectedStatus = statusComboBox.getValue();

        if (selectedStatus == null) {
            showMessage("Please select a progress status.");
            return;
        }

        try {

            selectedService.updateProgress(selectedStatus);

            if (saveCurrentEvent()) {
                serviceTable.refresh();
                showMessage("Service progress updated successfully.");
            }

        } catch (IllegalArgumentException e) {
            showMessage(e.getMessage());
        }
    }

    // Save follow-up note
    @FXML
    public void handleSaveFollowUpNote() {

        Service selectedService =
                serviceTable.getSelectionModel().getSelectedItem();

        if (selectedService == null) {
            showMessage("Please select a service.");
            return;
        }

        String note = followUpNoteArea.getText();

        try {

            selectedService.addFollowUpNote(note);

            if (saveCurrentEvent()) {
                serviceTable.refresh();
                showMessage("Follow-up note saved successfully.");
            }

        } catch (IllegalArgumentException e) {
            showMessage(e.getMessage());
        }
    }

    // Refresh service table
    @FXML
    public void handleRefresh() {
        loadServices();
    }

    // Save the modified event inside the complete event list
    private boolean saveCurrentEvent() {

        if (currentEvent == null) {
            showMessage("No event is selected.");
            return false;
        }

        try {

            List<WeddingEvent> events =
                    BinaryFileManager.loadList(EVENT_FILE);

            if (events == null) {
                showMessage("Could not load saved wedding events.");
                return false;
            }

            boolean eventFound = false;

            for (int i = 0; i < events.size(); i++) {

                WeddingEvent savedEvent = events.get(i);

                if (savedEvent.getEventId()
                        == currentEvent.getEventId()) {

                    events.set(i, currentEvent);
                    eventFound = true;
                    break;
                }
            }

            if (!eventFound) {
                showMessage(
                        "Selected event was not found in saved records.");
                return false;
            }

            BinaryFileManager.saveList(EVENT_FILE, events);

            return true;

        } catch (Exception e) {

            showMessage(
                    "Could not save event: " + e.getMessage());

            return false;
        }
    }

    private void showMessage(String message) {

        if (messageLabel != null) {
            messageLabel.setText(message);
        }
    }
}
