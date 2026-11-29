
package com.example.final_project_draft;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class BookingRequestController {

    @FXML
    private TextField requestIdField;

    @FXML
    private TextField customerNameField;

    @FXML
    private DatePicker eventDatePicker;

    @FXML
    private TextField guestCountField;

    @FXML
    private TextArea descriptionArea;

    @FXML
    private TableView<BookingRequest> bookingRequestTable;

    @FXML
    private TableColumn<BookingRequest, String> requestIdColumn;

    @FXML
    private TableColumn<BookingRequest, String> customerNameColumn;

    @FXML
    private TableColumn<BookingRequest, LocalDate> eventDateColumn;

    @FXML
    private TableColumn<BookingRequest, Integer> guestCountColumn;

    @FXML
    private TableColumn<BookingRequest, String> descriptionColumn;

    private final ObservableList<BookingRequest> requestList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        requestIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("requestId"));

        customerNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("customerName"));

        eventDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("eventDate"));

        guestCountColumn.setCellValueFactory(
                new PropertyValueFactory<>("guestCount"));

        descriptionColumn.setCellValueFactory(
                new PropertyValueFactory<>("description"));

        bookingRequestTable.setItems(requestList);

        bookingRequestTable.getSelectionModel()
                .selectedItemProperty()
                .addListener((observable, oldValue, newValue) -> {
                    if (newValue != null) {
                        showSelectedRequest(newValue);
                    }
                });
    }

    @FXML
    private void handleAddRequest() {

        String requestId = requestIdField.getText().trim();
        String customerName = customerNameField.getText().trim();
        LocalDate eventDate = eventDatePicker.getValue();
        String guestText = guestCountField.getText().trim();
        String description = descriptionArea.getText().trim();

        if (requestId.isEmpty()
                || customerName.isEmpty()
                || eventDate == null
                || guestText.isEmpty()
                || description.isEmpty()) {

            showAlert(Alert.AlertType.WARNING,
                    "Please fill in all booking request details.");
            return;
        }

        if (eventDate.isBefore(LocalDate.now())) {
            showAlert(Alert.AlertType.WARNING,
                    "Event date cannot be in the past.");
            return;
        }

        if (findRequestById(requestId) != null) {
            showAlert(Alert.AlertType.WARNING,
                    "This Request ID already exists.");
            return;
        }

        try {
            int guestCount = Integer.parseInt(guestText);

            if (guestCount <= 0) {
                showAlert(Alert.AlertType.WARNING,
                        "Guest count must be greater than zero.");
                return;
            }

            BookingRequest request = new BookingRequest(
                    requestId,
                    customerName,
                    eventDate,
                    guestCount,
                    description
            );

            requestList.add(request);

            handleClear();

            showAlert(Alert.AlertType.INFORMATION,
                    "Booking request added successfully.");

        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR,
                    "Guest count must be a valid whole number.");
        }
    }

    @FXML
    private void handleUpdateRequest() {

        String requestId = requestIdField.getText().trim();
        String customerName = customerNameField.getText().trim();
        LocalDate eventDate = eventDatePicker.getValue();
        String guestText = guestCountField.getText().trim();
        String description = descriptionArea.getText().trim();

        BookingRequest selectedRequest =
                bookingRequestTable.getSelectionModel().getSelectedItem();

        if (selectedRequest == null && !requestId.isEmpty()) {
            selectedRequest = findRequestById(requestId);
        }

        if (selectedRequest == null) {
            showAlert(Alert.AlertType.WARNING,
                    "Please select a booking request to update.");
            return;
        }

        if (requestId.isEmpty()
                || customerName.isEmpty()
                || eventDate == null
                || guestText.isEmpty()
                || description.isEmpty()) {

            showAlert(Alert.AlertType.WARNING,
                    "Please fill in all booking request details.");
            return;
        }

        if (eventDate.isBefore(LocalDate.now())) {
            showAlert(Alert.AlertType.WARNING,
                    "Event date cannot be in the past.");
            return;
        }

        BookingRequest duplicate = findRequestById(requestId);

        if (duplicate != null && duplicate != selectedRequest) {
            showAlert(Alert.AlertType.WARNING,
                    "This Request ID already belongs to another request.");
            return;
        }

        try {
            int guestCount = Integer.parseInt(guestText);

            if (guestCount <= 0) {
                showAlert(Alert.AlertType.WARNING,
                        "Guest count must be greater than zero.");
                return;
            }

            selectedRequest.setRequestId(requestId);
            selectedRequest.setCustomerName(customerName);
            selectedRequest.setEventDate(eventDate);
            selectedRequest.setGuestCount(guestCount);
            selectedRequest.setDescription(description);

            bookingRequestTable.refresh();
            handleClear();

            showAlert(Alert.AlertType.INFORMATION,
                    "Booking request updated successfully.");

        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR,
                    "Guest count must be a valid whole number.");
        }
    }

    @FXML
    private void handleDeleteRequest() {

        BookingRequest selectedRequest =
                bookingRequestTable.getSelectionModel().getSelectedItem();

        if (selectedRequest == null) {
            String requestId = requestIdField.getText().trim();

            if (!requestId.isEmpty()) {
                selectedRequest = findRequestById(requestId);
            }
        }

        if (selectedRequest == null) {
            showAlert(Alert.AlertType.WARNING,
                    "Please select or enter a valid Request ID.");
            return;
        }

        requestList.remove(selectedRequest);
        handleClear();

        showAlert(Alert.AlertType.INFORMATION,
                "Booking request deleted successfully.");
    }

    @FXML
    private void handleClear() {

        requestIdField.clear();
        customerNameField.clear();
        eventDatePicker.setValue(null);
        guestCountField.clear();
        descriptionArea.clear();

        bookingRequestTable.getSelectionModel().clearSelection();
    }

    private void showSelectedRequest(BookingRequest request) {

        requestIdField.setText(request.getRequestId());
        customerNameField.setText(request.getCustomerName());
        eventDatePicker.setValue(request.getEventDate());
        guestCountField.setText(
                String.valueOf(request.getGuestCount()));
        descriptionArea.setText(request.getDescription());
    }

    private BookingRequest findRequestById(String requestId) {

        for (BookingRequest request : requestList) {
            if (request.getRequestId().equalsIgnoreCase(requestId)) {
                return request;
            }
        }

        return null;
    }

    private void showAlert(Alert.AlertType type, String message) {

        Alert alert = new Alert(type);
        alert.setTitle("Booking Request Management");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    // Booking Request Model

    public static class BookingRequest {

        private String requestId;
        private String customerName;
        private LocalDate eventDate;
        private int guestCount;
        private String description;

        public BookingRequest(
                String requestId,
                String customerName,
                LocalDate eventDate,
                int guestCount,
                String description) {

            this.requestId = requestId;
            this.customerName = customerName;
            this.eventDate = eventDate;
            this.guestCount = guestCount;
            this.description = description;
        }

        public String getRequestId() {
            return requestId;
        }

        public void setRequestId(String requestId) {
            this.requestId = requestId;
        }

        public String getCustomerName() {
            return customerName;
        }

        public void setCustomerName(String customerName) {
            this.customerName = customerName;
        }

        public LocalDate getEventDate() {
            return eventDate;
        }

        public void setEventDate(LocalDate eventDate) {
            this.eventDate = eventDate;
        }

        public int getGuestCount() {
            return guestCount;
        }

        public void setGuestCount(int guestCount) {
            this.guestCount = guestCount;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }
    }
}
