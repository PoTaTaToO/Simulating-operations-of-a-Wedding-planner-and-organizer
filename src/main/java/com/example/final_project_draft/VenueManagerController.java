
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

public class VenueManagerController {

    @FXML
    private TextField venueIdField;

    @FXML
    private TextField venueNameField;

    @FXML
    private TextField locationField;

    @FXML
    private TextField capacityField;

    @FXML
    private TextField priceField;

    @FXML
    private ComboBox<String> availabilityComboBox;

    @FXML
    private TableView<Venue> venueTable;

    @FXML
    private TableColumn<Venue, String> venueIdColumn;

    @FXML
    private TableColumn<Venue, String> venueNameColumn;

    @FXML
    private TableColumn<Venue, String> locationColumn;

    @FXML
    private TableColumn<Venue, Integer> capacityColumn;

    @FXML
    private TableColumn<Venue, Double> priceColumn;

    @FXML
    private TableColumn<Venue, Boolean> availabilityColumn;

    private final ObservableList<Venue> venueList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        venueIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("venueId"));

        venueNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("venueName"));

        locationColumn.setCellValueFactory(
                new PropertyValueFactory<>("location"));

        capacityColumn.setCellValueFactory(
                new PropertyValueFactory<>("capacity"));

        priceColumn.setCellValueFactory(
                new PropertyValueFactory<>("price"));

        availabilityColumn.setCellValueFactory(
                new PropertyValueFactory<>("available"));

        availabilityComboBox.setItems(
                FXCollections.observableArrayList("Available", "Unavailable"));

        availabilityComboBox.setValue("Available");

        venueTable.setItems(venueList);
    }

    @FXML
    private void handleAddVenue() {

        String venueId = venueIdField.getText().trim();
        String venueName = venueNameField.getText().trim();
        String location = locationField.getText().trim();
        String capacityText = capacityField.getText().trim();
        String priceText = priceField.getText().trim();
        String availability = availabilityComboBox.getValue();

        if (venueId.isEmpty() || venueName.isEmpty()
                || location.isEmpty() || capacityText.isEmpty()
                || priceText.isEmpty() || availability == null) {

            showAlert(Alert.AlertType.WARNING,
                    "Missing Information",
                    "Please fill in all venue details.");
            return;
        }

        try {
            int capacity = Integer.parseInt(capacityText);
            double price = Double.parseDouble(priceText);

            if (capacity <= 0 || price < 0) {
                showAlert(Alert.AlertType.WARNING,
                        "Invalid Information",
                        "Capacity must be greater than zero and price cannot be negative.");
                return;
            }

            for (Venue venue : venueList) {
                if (venue.getVenueId().equalsIgnoreCase(venueId)) {
                    showAlert(Alert.AlertType.WARNING,
                            "Duplicate Venue ID",
                            "This Venue ID already exists.");
                    return;
                }
            }

            boolean isAvailable = availability.equals("Available");

            Venue venue = new Venue(
                    venueId,
                    venueName,
                    location,
                    capacity,
                    price,
                    isAvailable
            );

            venueList.add(venue);
            venueTable.refresh();

            clearFields();

            showAlert(Alert.AlertType.INFORMATION,
                    "Success",
                    "Venue added successfully.");

        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR,
                    "Invalid Input",
                    "Capacity must be a whole number and price must be numeric.");
        }
    }

    @FXML
    private void handleDeleteVenue() {

        Venue selectedVenue = venueTable.getSelectionModel()
                .getSelectedItem();

        if (selectedVenue == null) {
            showAlert(Alert.AlertType.WARNING,
                    "No Selection",
                    "Please select a venue to delete.");
            return;
        }

        venueList.remove(selectedVenue);
        venueTable.refresh();

        showAlert(Alert.AlertType.INFORMATION,
                "Deleted",
                "Venue deleted successfully.");
    }

    @FXML
    private void handleClear() {
        clearFields();
        venueTable.getSelectionModel().clearSelection();
    }

    private void clearFields() {
        venueIdField.clear();
        venueNameField.clear();
        locationField.clear();
        capacityField.clear();
        priceField.clear();
        availabilityComboBox.setValue("Available");
    }

    @FXML
    private void handleBackToDashboard() {
        openPage("venueManagerDashboard.fxml");
    }

    private void openPage(String fxmlFile) {

        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(fxmlFile));

            Parent root = loader.load();

            Stage stage = (Stage) venueTable.getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle("Venue Manager Dashboard");
            stage.show();

        } catch (IOException | RuntimeException e) {
            showAlert(Alert.AlertType.ERROR,
                    "Navigation Error",
                    "Could not open " + fxmlFile + "\n" + e.getMessage());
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

