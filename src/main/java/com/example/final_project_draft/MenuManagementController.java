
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

public class MenuManagementController {

    @FXML
    private TextField itemNameField;

    @FXML
    private TextField categoryField;

    @FXML
    private TextField priceField;

    @FXML
    private TableView<MenuItem> menuTable;

    @FXML
    private TableColumn<MenuItem, String> itemNameColumn;

    @FXML
    private TableColumn<MenuItem, String> categoryColumn;

    @FXML
    private TableColumn<MenuItem, Double> priceColumn;

    private final ObservableList<MenuItem> menuList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        itemNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("itemName"));

        categoryColumn.setCellValueFactory(
                new PropertyValueFactory<>("category"));

        priceColumn.setCellValueFactory(
                new PropertyValueFactory<>("price"));

        menuTable.setItems(menuList);
    }

    @FXML
    private void handleAddMenuItem() {

        String itemName = itemNameField.getText().trim();
        String category = categoryField.getText().trim();
        String priceText = priceField.getText().trim();

        if (itemName.isEmpty()
                || category.isEmpty()
                || priceText.isEmpty()) {

            showAlert(Alert.AlertType.WARNING,
                    "Missing Information",
                    "Please fill in all fields.");

            return;
        }

        double price;

        try {
            price = Double.parseDouble(priceText);

            if (price <= 0) {
                throw new NumberFormatException();
            }

        } catch (NumberFormatException e) {

            showAlert(Alert.AlertType.WARNING,
                    "Invalid Price",
                    "Please enter a valid positive price.");

            return;
        }

        MenuItem menuItem = new MenuItem(
                itemName,
                category,
                price
        );

        menuList.add(menuItem);

        menuTable.refresh();

        clearFields();

        showAlert(Alert.AlertType.INFORMATION,
                "Success",
                "Menu item added successfully.");
    }

    @FXML
    private void handleClear() {
        clearFields();
    }

    private void clearFields() {

        itemNameField.clear();
        categoryField.clear();
        priceField.clear();
    }

    @FXML
    private void handleBackToDashboard() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("cateringManagerDashboard.fxml")
            );

            Parent root = loader.load();

            Stage stage = (Stage) menuTable
                    .getScene()
                    .getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle("Catering Manager Dashboard");
            stage.show();

        } catch (IOException | NullPointerException e) {

            showAlert(Alert.AlertType.ERROR,
                    "Navigation Error",
                    "Unable to open Catering Dashboard.\n"
                            + e.getMessage());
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
