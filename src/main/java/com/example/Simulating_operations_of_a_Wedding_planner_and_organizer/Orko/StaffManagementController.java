
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko.util.BinaryFileManager;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class StaffManagementController {

    @FXML private TextField staffNameField;
    @FXML private TextField staffRoleField;
    @FXML private TextField responsibilityField;
    @FXML private TextField contactField;

    @FXML private TableView<Staff> staffTable;
    @FXML private TableColumn<Staff, Integer> staffIdColumn;
    @FXML private TableColumn<Staff, String> staffNameColumn;
    @FXML private TableColumn<Staff, String> staffRoleColumn;
    @FXML private TableColumn<Staff, String> responsibilityColumn;
    @FXML private TableColumn<Staff, String> contactColumn;

    @FXML private Label messageLabel;

    private WeddingEvent currentEvent;

    private final ObservableList<Staff> staffList =
            FXCollections.observableArrayList();

    private static final String EVENT_FILE =
            "data/wedding_events.dat";

    @FXML
    public void initialize() {

        staffIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("staffId"));

        staffNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("staffName"));

        staffRoleColumn.setCellValueFactory(
                new PropertyValueFactory<>("staffRole"));

        responsibilityColumn.setCellValueFactory(
                new PropertyValueFactory<>("responsibility"));

        contactColumn.setCellValueFactory(
                new PropertyValueFactory<>("contactNumber"));

        staffTable.setItems(staffList);
    }

    public void setWeddingEvent(WeddingEvent event) {
        currentEvent = event;
        loadStaff();
    }

    @FXML
    public void handleAddStaff() {

        if (currentEvent == null) {
            showMessage("No wedding event selected.");
            return;
        }

        String name = staffNameField.getText().trim();
        String role = staffRoleField.getText().trim();
        String responsibility =
                responsibilityField.getText().trim();
        String contact = contactField.getText().trim();

        if (name.isEmpty() || role.isEmpty()
                || responsibility.isEmpty() || contact.isEmpty()) {
            showMessage("Please fill in all staff fields.");
            return;
        }

        try {
            int staffId = 1;

            for (Staff staff : currentEvent.getStaffMembers()) {
                staffId = Math.max(staffId, staff.getStaffId() + 1);
            }

            Staff staff = new Staff(
                    staffId, name, role, responsibility, contact);

            if (!staff.validateStaff()) {
                showMessage("Invalid staff information.");
                return;
            }

            currentEvent.addStaff(staff);
            saveCurrentEvent();

            clearFields();
            loadStaff();

            showMessage("Staff member added successfully.");

        } catch (Exception e) {
            showMessage("Could not add staff: " + e.getMessage());
        }
    }

    @FXML
    public void handleDeleteStaff() {

        if (currentEvent == null) {
            showMessage("No wedding event selected.");
            return;
        }

        Staff selected =
                staffTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showMessage("Please select a staff member.");
            return;
        }

        try {
            // Fixed: Passing Staff object instead of int
            currentEvent.removeStaff(selected);

            saveCurrentEvent();
            loadStaff();

            showMessage("Staff member deleted successfully.");

        } catch (Exception e) {
            showMessage("Could not delete staff: " + e.getMessage());
        }
    }

    @FXML
    public void handleRefresh() {
        loadStaff();
    }

    private void loadStaff() {

        staffList.clear();

        if (currentEvent != null
                && currentEvent.getStaffMembers() != null) {

            staffList.addAll(currentEvent.getStaffMembers());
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

        staffNameField.clear();
        staffRoleField.clear();
        responsibilityField.clear();
        contactField.clear();
    }

    private void showMessage(String message) {
        messageLabel.setText(message);
    }
}
