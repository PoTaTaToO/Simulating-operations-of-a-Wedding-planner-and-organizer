

package com.example.final_project_draft;

import com.example.final_project_draft.Util.BinaryFileManager;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class CateringPricingController {

    private static final String FILE_NAME = "cateringPricing.dat";

    @FXML
    private TextField packageNameField;

    @FXML
    private TextField pricePerPersonField;

    @FXML
    private TextField minimumGuestsField;

    @FXML
    private TextField descriptionField;

    @FXML
    private TableView<CateringPricing> pricingTable;

    private final ObservableList<CateringPricing> pricingList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        if (pricingTable != null) {
            pricingTable.setItems(pricingList);
        }

        loadPricing();
    }

    @FXML
    public void addPricing() {
        try {
            String name = packageNameField.getText().trim();
            String description = descriptionField.getText().trim();

            if (name.isEmpty() || description.isEmpty()
                    || pricePerPersonField.getText().trim().isEmpty()
                    || minimumGuestsField.getText().trim().isEmpty()) {

                showAlert("Please fill in all fields.");
                return;
            }

            double price = Double.parseDouble(
                    pricePerPersonField.getText().trim()
            );

            int minimumGuests = Integer.parseInt(
                    minimumGuestsField.getText().trim()
            );

            if (price < 0 || minimumGuests <= 0) {
                showAlert("Please enter valid pricing details.");
                return;
            }

            CateringPricing pricing = new CateringPricing(
                    name, price, minimumGuests, description
            );

            pricingList.add(pricing);
            savePricing();
            clearFields();

            showAlert("Catering pricing added successfully.");

        } catch (NumberFormatException e) {
            showAlert("Please enter valid numeric values.");
        }
    }

    @FXML
    public void loadPricing() {
        pricingList.clear();

        pricingList.addAll(
                BinaryFileManager.<CateringPricing>loadList(FILE_NAME)
        );
    }

    @FXML
    public void savePricing() {
        BinaryFileManager.saveList(FILE_NAME, pricingList);
    }

    @FXML
    public void deletePricing() {
        if (pricingTable == null) {
            return;
        }

        CateringPricing selected =
                pricingTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Please select a pricing record to delete.");
            return;
        }

        pricingList.remove(selected);
        savePricing();

        showAlert("Pricing record deleted successfully.");
    }

    private void clearFields() {
        packageNameField.clear();
        pricePerPersonField.clear();
        minimumGuestsField.clear();
        descriptionField.clear();
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
