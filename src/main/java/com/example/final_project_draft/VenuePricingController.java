package com.example.final_project_draft;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class VenuePricingController {

    @FXML
    private TextField pricingIdField;

    @FXML
    private TextField venueIdField;

    @FXML
    private TextField basePriceField;

    @FXML
    private TextField additionalChargeField;

    @FXML
    private TextField discountField;

    @FXML
    private TableView<VenuePricing> pricingTable;

    @FXML
    private TableColumn<VenuePricing, Integer> pricingIdColumn;

    @FXML
    private TableColumn<VenuePricing, Integer> venueIdColumn;

    @FXML
    private TableColumn<VenuePricing, Double> basePriceColumn;

    @FXML
    private TableColumn<VenuePricing, Double> additionalChargeColumn;

    @FXML
    private TableColumn<VenuePricing, Double> discountColumn;

    private final ObservableList<VenuePricing> pricingList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        pricingIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("pricingId"));

        venueIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("venueId"));

        basePriceColumn.setCellValueFactory(
                new PropertyValueFactory<>("basePrice"));

        additionalChargeColumn.setCellValueFactory(
                new PropertyValueFactory<>("additionalCharge"));

        discountColumn.setCellValueFactory(
                new PropertyValueFactory<>("discount"));

        pricingTable.setItems(pricingList);
    }

    @FXML
    private void handleAddPricing() {
        try {
            int pricingId = Integer.parseInt(
                    pricingIdField.getText().trim());

            int venueId = Integer.parseInt(
                    venueIdField.getText().trim());

            double basePrice = Double.parseDouble(
                    basePriceField.getText().trim());

            double additionalCharge = Double.parseDouble(
                    additionalChargeField.getText().trim());

            double discount = Double.parseDouble(
                    discountField.getText().trim());

            if (basePrice < 0 || additionalCharge < 0 || discount < 0) {
                showAlert("Price values cannot be negative.");
                return;
            }

            if (findPricing(pricingId) != null) {
                showAlert("Pricing ID already exists.");
                return;
            }

            VenuePricing pricing = new VenuePricing(
                    pricingId,
                    venueId,
                    basePrice,
                    additionalCharge,
                    discount
            );

            pricingList.add(pricing);
            clearFields();

        } catch (NumberFormatException e) {
            showAlert("Please enter valid numeric values.");
        }
    }

    @FXML
    private void handleDeletePricing() {
        VenuePricing selectedPricing =
                pricingTable.getSelectionModel().getSelectedItem();

        if (selectedPricing == null) {
            showAlert("Please select a pricing record.");
            return;
        }

        pricingList.remove(selectedPricing);
        clearFields();
    }

    @FXML
    private void handleCalculatePrice() {
        VenuePricing selectedPricing =
                pricingTable.getSelectionModel().getSelectedItem();

        if (selectedPricing == null) {
            showAlert("Please select a pricing record.");
            return;
        }

        double total = selectedPricing.calculateTotalPrice();

        showAlert("Total Venue Price: " + total);
    }

    @FXML
    private void handleClearFields() {
        clearFields();
    }

    private VenuePricing findPricing(int pricingId) {
        for (VenuePricing pricing : pricingList) {
            if (pricing.getPricingId() == pricingId) {
                return pricing;
            }
        }

        return null;
    }

    private void clearFields() {
        pricingIdField.clear();
        venueIdField.clear();
        basePriceField.clear();
        additionalChargeField.clear();
        discountField.clear();
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Venue Pricing");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
