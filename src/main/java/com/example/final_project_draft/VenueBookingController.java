package com.example.final_project_draft;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class VenueBookingController {

    @FXML
    private TextField bookingIdField;

    @FXML
    private TextField venueIdField;

    @FXML
    private TextField customerNameField;

    @FXML
    private TextField eventDateField;

    @FXML
    private TextField eventTypeField;

    @FXML
    private TextField guestCountField;

    @FXML
    private TableView<VenueBooking> bookingTable;

    @FXML
    private TableColumn<VenueBooking, Integer> bookingIdColumn;

    @FXML
    private TableColumn<VenueBooking, Integer> venueIdColumn;

    @FXML
    private TableColumn<VenueBooking, String> customerNameColumn;

    @FXML
    private TableColumn<VenueBooking, String> eventDateColumn;

    @FXML
    private TableColumn<VenueBooking, String> eventTypeColumn;

    @FXML
    private TableColumn<VenueBooking, Integer> guestCountColumn;

    @FXML
    private TableColumn<VenueBooking, String> statusColumn;

    private final ObservableList<VenueBooking> bookingList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        bookingIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("bookingId"));
        venueIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("venueId"));
        customerNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("customerName"));
        eventDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("eventDate"));
        eventTypeColumn.setCellValueFactory(
                new PropertyValueFactory<>("eventType"));
        guestCountColumn.setCellValueFactory(
                new PropertyValueFactory<>("guestCount"));
        statusColumn.setCellValueFactory(
                new PropertyValueFactory<>("status"));

        bookingTable.setItems(bookingList);
    }

    @FXML
    private void handleAddBooking() {
        try {
            int bookingId = Integer.parseInt(bookingIdField.getText().trim());
            int venueId = Integer.parseInt(venueIdField.getText().trim());
            int guestCount = Integer.parseInt(guestCountField.getText().trim());

            String customerName = customerNameField.getText().trim();
            String eventDate = eventDateField.getText().trim();
            String eventType = eventTypeField.getText().trim();

            if (customerName.isEmpty() || eventDate.isEmpty()
                    || eventType.isEmpty() || guestCount <= 0) {
                showAlert("Please enter valid booking information.");
                return;
            }

            if (findBooking(bookingId) != null) {
                showAlert("Booking ID already exists.");
                return;
            }

            VenueBooking booking = new VenueBooking(
                    bookingId,
                    venueId,
                    customerName,
                    eventDate,
                    eventType,
                    guestCount,
                    "Pending"
            );

            bookingList.add(booking);
            clearFields();

        } catch (NumberFormatException e) {
            showAlert("Please enter valid booking ID, venue ID and guest count.");
        }
    }

    @FXML
    private void handleConfirmBooking() {
        VenueBooking booking = getSelectedBooking();

        if (booking == null) {
            showAlert("Please select a booking first.");
            return;
        }

        new VenueBookingAction(booking).confirmBooking();
        bookingTable.refresh();
    }

    @FXML
    private void handleCancelBooking() {
        VenueBooking booking = getSelectedBooking();

        if (booking == null) {
            showAlert("Please select a booking first.");
            return;
        }

        new VenueBookingAction(booking).cancelBooking();
        bookingTable.refresh();
    }

    @FXML
    private void handleDeleteBooking() {
        VenueBooking booking = getSelectedBooking();

        if (booking == null) {
            showAlert("Please select a booking first.");
            return;
        }

        bookingList.remove(booking);
        clearFields();
    }

    @FXML
    private void handleClearFields() {
        clearFields();
    }

    private VenueBooking findBooking(int bookingId) {
        for (VenueBooking booking : bookingList) {
            if (booking.getBookingId() == bookingId) {
                return booking;
            }
        }
        return null;
    }

    private VenueBooking getSelectedBooking() {
        return bookingTable.getSelectionModel().getSelectedItem();
    }

    private void clearFields() {
        bookingIdField.clear();
        venueIdField.clear();
        customerNameField.clear();
        eventDateField.clear();
        eventTypeField.clear();
        guestCountField.clear();
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Venue Booking");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
