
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

public class VenueManagementController {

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
                FXCollections.observableArrayList(
                        "Available", "Not Available"
                )
        );

        availabilityComboBox.setValue("Available");

        venueTable.setItems(venueList);
    }

    @FXML
    private void handleAddVenue() {

        String id = venueIdField.getText().trim();
        String name = venueNameField.getText().trim();
        String location = locationField.getText().trim();
        String capacityText = capacityField.getText().trim();
        String priceText = priceField.getText().trim();
        String availability = availabilityComboBox.getValue();

        if (id.isEmpty() || name.isEmpty() || location.isEmpty()
                || capacityText.isEmpty() || priceText.isEmpty()
                || availability == null) {

            showAlert(Alert.AlertType.WARNING,
                    "Please fill in all venue details.");

            return;
        }

        try {

            int capacity = Integer.parseInt(capacityText);
            double price = Double.parseDouble(priceText);

            if (capacity <= 0 || price < 0) {
                showAlert(Alert.AlertType.WARNING,
                        "Capacity must be positive and price cannot be negative.");
                return;
            }

            for (Venue venue : venueList) {
                if (venue.getVenueId().equalsIgnoreCase(id)) {
                    showAlert(Alert.AlertType.WARNING,
                            "A venue with this ID already exists.");
                    return;
                }
            }

            boolean isAvailable = availability.equals("Available");

            Venue venue = new Venue(
                    id,
                    name,
                    location,
                    capacity,
                    price,
                    isAvailable
            );

            venueList.add(venue);

            clearFields();

            showAlert(Alert.AlertType.INFORMATION,
                    "Venue added successfully.");

        } catch (NumberFormatException e) {

            showAlert(Alert.AlertType.ERROR,
                    "Capacity must be a whole number and price must be numeric.");
        }
    }

    @FXML
    private void handleDeleteVenue() {

        Venue selectedVenue = venueTable.getSelectionModel()
                .getSelectedItem();

        if (selectedVenue == null) {
            showAlert(Alert.AlertType.WARNING,
                    "Please select a venue to delete.");
            return;
        }

        venueList.remove(selectedVenue);

        showAlert(Alert.AlertType.INFORMATION,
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

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("venueManagerDashboard.fxml")
            );

            Parent root = loader.load();

            Stage stage = (Stage) venueTable.getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle("Venue Manager Dashboard");
            stage.show();

        } catch (IOException | NullPointerException e) {

            showAlert(Alert.AlertType.ERROR,
                    "Unable to open Venue Dashboard.\n" + e.getMessage());
        }
    }

    private void showAlert(Alert.AlertType type, String message) {

        Alert alert = new Alert(type);
        alert.setTitle("Venue Management");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
