
package com.example.final_project_draft;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;

public class CateringBookingController {

    @FXML
    private TextField customerNameField;

    @FXML
    private TextField customerEmailField;

    @FXML
    private TextField packageNameField;

    @FXML
    private DatePicker eventDateField;

    @FXML
    private TextField guestCountField;

    @FXML
    private TextField totalPriceField;

    @FXML
    private TableView<CateringBooking> bookingTable;

    @FXML
    private TableColumn<CateringBooking, String> bookingIdColumn;

    @FXML
    private TableColumn<CateringBooking, String> customerNameColumn;

    @FXML
    private TableColumn<CateringBooking, String> customerEmailColumn;

    @FXML
    private TableColumn<CateringBooking, String> packageNameColumn;

    @FXML
    private TableColumn<CateringBooking, String> eventDateColumn;

    @FXML
    private TableColumn<CateringBooking, Integer> guestCountColumn;

    @FXML
    private TableColumn<CateringBooking, Double> totalPriceColumn;

    private final ObservableList<CateringBooking> bookingList =
            FXCollections.observableArrayList();

    private int bookingCounter = 1;

    @FXML
    public void initialize() {

        bookingIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("bookingId"));

        customerNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("customerName"));

        customerEmailColumn.setCellValueFactory(
                new PropertyValueFactory<>("customerEmail"));

        packageNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("packageName"));

        eventDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("eventDate"));

        guestCountColumn.setCellValueFactory(
                new PropertyValueFactory<>("guestCount"));

        totalPriceColumn.setCellValueFactory(
                new PropertyValueFactory<>("totalPrice"));

        bookingTable.setItems(bookingList);
    }

    @FXML
    private void handleAddBooking() {

        String customerName = customerNameField.getText().trim();
        String customerEmail = customerEmailField.getText().trim();
        String packageName = packageNameField.getText().trim();

        LocalDate eventDate = eventDateField.getValue();

        String guestText = guestCountField.getText().trim();
        String priceText = totalPriceField.getText().trim();

        if (customerName.isEmpty()
                || customerEmail.isEmpty()
                || packageName.isEmpty()
                || eventDate == null
                || guestText.isEmpty()
                || priceText.isEmpty()) {

            showAlert(
                    Alert.AlertType.WARNING,
                    "Please fill in all booking details."
            );

            return;
        }

        if (!customerEmail.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

            showAlert(
                    Alert.AlertType.WARNING,
                    "Please enter a valid email address."
            );

            return;
        }

        if (eventDate.isBefore(LocalDate.now())) {

            showAlert(
                    Alert.AlertType.WARNING,
                    "Event date cannot be in the past."
            );

            return;
        }

        try {

            int guestCount = Integer.parseInt(guestText);
            double totalPrice = Double.parseDouble(priceText);

            if (guestCount <= 0 || totalPrice < 0) {

                showAlert(
                        Alert.AlertType.WARNING,
                        "Guest count must be positive and price cannot be negative."
                );

                return;
            }

            String bookingId = String.format(
                    "CB%04d", bookingCounter
            );

            CateringBooking booking = new CateringBooking(
                    bookingId,
                    customerName,
                    customerEmail,
                    packageName,
                    eventDate.toString(),
                    guestCount,
                    totalPrice
            );

            bookingList.add(booking);
            bookingCounter++;

            handleClear();

            showAlert(
                    Alert.AlertType.INFORMATION,
                    "Booking added successfully.\nBooking ID: "
                            + bookingId
            );

        } catch (NumberFormatException e) {

            showAlert(
                    Alert.AlertType.ERROR,
                    "Guest count must be a whole number and price must be numeric."
            );
        }
    }

    @FXML
    private void handleClear() {

        customerNameField.clear();
        customerEmailField.clear();
        packageNameField.clear();
        eventDateField.setValue(null);
        guestCountField.clear();
        totalPriceField.clear();
    }

    @FXML
    private void handleBackToDashboard() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "cateringManagerDashboard.fxml"
                    )
            );

            Parent root = loader.load();

            Stage stage = (Stage) bookingTable
                    .getScene()
                    .getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle("Catering Manager Dashboard");
            stage.show();

        } catch (IOException | NullPointerException e) {

            showAlert(
                    Alert.AlertType.ERROR,
                    "Unable to open Catering Dashboard.\n"
                            + e.getMessage()
            );
        }
    }

    private void showAlert(
            Alert.AlertType type,
            String message) {

        Alert alert = new Alert(type);
        alert.setTitle("Catering Booking");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
