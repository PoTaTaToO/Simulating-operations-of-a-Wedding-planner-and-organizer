
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;

public class VenueSelectionController {

    @FXML
    private TextField locationField;

    @FXML
    private TextField guestCountField;

    @FXML
    private TableView<Venue> venueTable;

    @FXML
    private TableColumn<Venue, Integer> venueIdColumn;

    @FXML
    private TableColumn<Venue, String> venueNameColumn;

    @FXML
    private TableColumn<Venue, String> venueLocationColumn;

    @FXML
    private TableColumn<Venue, Integer> venueCapacityColumn;

    @FXML
    private TableColumn<Venue, Double> venueCostColumn;

    @FXML
    private Label messageLabel;

    private WeddingPlan currentPlan;

    private final ObservableList<Venue> venueList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        // Directly read values from Venue objects.
        // This avoids PropertyValueFactory reflection issues.

        venueIdColumn.setCellValueFactory(cellData ->
                new ReadOnlyObjectWrapper<>(
                        cellData.getValue().getVenueId()
                )
        );

        venueNameColumn.setCellValueFactory(cellData ->
                new ReadOnlyStringWrapper(
                        cellData.getValue().getVenueName()
                )
        );

        venueLocationColumn.setCellValueFactory(cellData ->
                new ReadOnlyStringWrapper(
                        cellData.getValue().getLocation()
                )
        );

        venueCapacityColumn.setCellValueFactory(cellData ->
                new ReadOnlyObjectWrapper<>(
                        cellData.getValue().getCapacity()
                )
        );

        venueCostColumn.setCellValueFactory(cellData ->
                new ReadOnlyObjectWrapper<>(
                        cellData.getValue().getRentalCost()
                )
        );

        venueTable.setItems(venueList);

        loadAllVenues();
    }

    // Receive the client's current wedding plan.
    public void setWeddingPlan(WeddingPlan plan) {

        if (plan == null) {
            showMessage("No wedding plan was selected.");
            return;
        }

        currentPlan = plan;

        if (plan.getLocation() != null) {
            locationField.setText(plan.getLocation());
        }

        if (plan.getExpectedGuests() > 0) {
            guestCountField.setText(
                    String.valueOf(plan.getExpectedGuests())
            );
        }

        loadAllVenues();
    }

    // Load and display all venues.
    @FXML
    public void loadAllVenues() {

        try {
            venueList.setAll(VenueDataManager.loadVenues());

            venueTable.refresh();

            showMessage(
                    venueList.size() + " venue(s) available."
            );

        } catch (Exception e) {
            showMessage(
                    "Could not load venues: " + e.getMessage()
            );
            e.printStackTrace();
        }
    }

    // Search venues by location and guest capacity.
    @FXML
    public void handleSearchVenues() {

        try {
            String location = locationField.getText().trim();
            String guestText = guestCountField.getText().trim();

            if (guestText.isEmpty()) {
                showMessage("Please enter expected guest count.");
                return;
            }

            int guests = Integer.parseInt(guestText);

            if (guests <= 0) {
                showMessage(
                        "Guest count must be greater than zero."
                );
                return;
            }

            venueList.setAll(
                    VenueDataManager.searchVenues(location, guests)
            );

            venueTable.refresh();

            showMessage(
                    venueList.size() + " matching venue(s) found."
            );

        } catch (NumberFormatException e) {
            showMessage("Please enter a valid guest count.");

        } catch (Exception e) {
            showMessage(
                    "Could not search venues: " + e.getMessage()
            );
            e.printStackTrace();
        }
    }

    // Select a venue for the current wedding plan.
    @FXML
    public void handleSelectVenue() {

        if (currentPlan == null) {
            showMessage("Please load a wedding plan first.");
            return;
        }

        Venue selectedVenue =
                venueTable.getSelectionModel().getSelectedItem();

        if (selectedVenue == null) {
            showMessage("Please select a venue.");
            return;
        }

        try {
            String guestText = guestCountField.getText().trim();

            int guests;

            if (guestText.isEmpty()) {
                guests = currentPlan.getExpectedGuests();
            } else {
                guests = Integer.parseInt(guestText);
            }

            if (guests <= 0) {
                showMessage("Please enter a valid guest count.");
                return;
            }

            if (!selectedVenue.canAccommodate(guests)) {
                showMessage(
                        "Selected venue cannot accommodate all guests."
                );
                return;
            }

            if (!selectedVenue.isAvailable()) {
                showMessage("Selected venue is not available.");
                return;
            }

            currentPlan.selectVenue(selectedVenue);

            ClientDataManager.saveWeddingPlan(currentPlan);

            showMessage(
                    selectedVenue.getVenueName()
                            + " selected and saved successfully."
            );

        } catch (NumberFormatException e) {
            showMessage("Please enter a valid guest count.");

        } catch (Exception e) {
            showMessage(
                    "Could not select venue: " + e.getMessage()
            );
            e.printStackTrace();
        }
    }

    // Clear search fields and reload all venues.
    @FXML
    public void handleClearSearch() {

        locationField.clear();

        if (currentPlan != null) {
            guestCountField.setText(
                    String.valueOf(currentPlan.getExpectedGuests())
            );
        } else {
            guestCountField.clear();
        }

        loadAllVenues();
    }

    private void showMessage(String message) {

        if (messageLabel != null) {
            messageLabel.setText(message);
        }
    }
}
