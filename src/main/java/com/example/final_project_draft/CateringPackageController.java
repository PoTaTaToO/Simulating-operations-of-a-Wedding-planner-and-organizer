
package com.example.final_project_draft;

import com.example.final_project_draft.Util.BinaryFileManager;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class CateringPackageController {

    private static final String FILE_NAME = "cateringPackages.dat";

    @FXML
    private TextField packageIdField;

    @FXML
    private TextField packageNameField;

    @FXML
    private TextField descriptionField;

    @FXML
    private TextField priceField;

    @FXML
    private TextField servingsField;

    @FXML
    private TableView<CateringPackage> packageTable;

    private final ObservableList<CateringPackage> packageList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        if (packageTable != null) {
            packageTable.setItems(packageList);
        }

        loadPackages();
    }

    @FXML
    public void addPackage() {
        try {
            String id = packageIdField.getText().trim();
            String name = packageNameField.getText().trim();
            String description = descriptionField.getText().trim();

            if (id.isEmpty() || name.isEmpty() || description.isEmpty()
                    || priceField.getText().trim().isEmpty()
                    || servingsField.getText().trim().isEmpty()) {

                showAlert("Please fill in all fields.");
                return;
            }

            double price = Double.parseDouble(priceField.getText().trim());
            int servings = Integer.parseInt(servingsField.getText().trim());

            if (price < 0 || servings <= 0) {
                showAlert("Enter a valid price and serving count.");
                return;
            }

            CateringPackage cateringPackage = new CateringPackage(
                    id, name, description, price, servings
            );

            packageList.add(cateringPackage);

            savePackages();
            clearFields();

            showAlert("Catering package added successfully.");

        } catch (NumberFormatException e) {
            showAlert("Please enter valid numeric values.");
        }
    }

    @FXML
    public void loadPackages() {
        packageList.clear();

        packageList.addAll(
                BinaryFileManager.<CateringPackage>loadList(FILE_NAME)
        );
    }

    @FXML
    public void savePackages() {
        BinaryFileManager.saveList(FILE_NAME, packageList);
    }

    @FXML
    public void deletePackage() {
        if (packageTable == null) {
            return;
        }

        CateringPackage selected =
                packageTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Please select a package to delete.");
            return;
        }

        packageList.remove(selected);
        savePackages();

        showAlert("Catering package deleted successfully.");
    }

    private void clearFields() {
        packageIdField.clear();
        packageNameField.clear();
        descriptionField.clear();
        priceField.clear();
        servingsField.clear();
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
