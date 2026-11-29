
package com.example.final_project_draft;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

public class VenueAvailabilityController {

    @FXML
    private TextField venueIdField;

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

        venueTable.setItems(venueList);

        loadDemoVenues();
    }

    private void loadDemoVenues() {

        venueList.clear();

        venueList.addAll(
                new Venue("V001", "Grand Palace",
                        "Dhaka", 500, 50000, true),

                new Venue("V002", "Royal Convention",
                        "Uttara", 300, 35000, true),

                new Venue("V003", "Dream Garden",
                        "Gulshan", 200, 25000, false)
        );

        venueTable.setItems(venueList);
        venueTable.refresh();
    }

    @FXML
    private void handleSearch() {

        String searchText = venueIdField.getText()
                .trim()
                .toLowerCase();

        if (searchText.isEmpty()) {
            showAlert(
                    Alert.AlertType.WARNING,
                    "Missing Information",
                    "Please enter a Venue ID or Venue Name."
            );
            return;
        }

        List<Venue> results = venueList.stream()
                .filter(venue -> {

                    String venueId = venue.getVenueId() == null
                            ? ""
                            : venue.getVenueId().toLowerCase();

                    String venueName = venue.getVenueName() == null
                            ? ""
                            : venue.getVenueName().toLowerCase();

                    return venueId.contains(searchText)
                            || venueName.contains(searchText);
                })
                .collect(Collectors.toList());

        venueTable.setItems(
                FXCollections.observableArrayList(results)
        );

        if (results.isEmpty()) {

            showAlert(
                    Alert.AlertType.INFORMATION,
                    "Not Found",
                    "No venue found with ID or Name: "
                            + venueIdField.getText().trim()
            );
        }
    }

    @FXML
    private void handleShowAll() {

        venueTable.setItems(venueList);
        venueTable.refresh();
        venueIdField.clear();
    }

    @FXML
    private void handleClear() {

        venueIdField.clear();
        venueTable.setItems(venueList);
        venueTable.refresh();
    }

    @FXML
    private void handleVenueDashboard() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "venueManagerDashboard.fxml")
            );

            Parent root = loader.load();

            Stage stage = (Stage) venueIdField
                    .getScene()
                    .getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle("Venue Manager Dashboard");
            stage.show();

        } catch (IOException | NullPointerException e) {

            showAlert(
                    Alert.AlertType.ERROR,
                    "Navigation Error",
                    "Unable to open Venue Dashboard.\n"
                            + e.getMessage()
            );
        }
    }

    private void showAlert(
            Alert.AlertType type,
            String title,
            String message) {

        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
