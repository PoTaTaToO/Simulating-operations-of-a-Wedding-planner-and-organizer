package com.example.final_project_draft;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import com.example.final_project_draft.Util.BinaryFileManager;

public class CateringManagerController {

    private static final String FILE_NAME = "cateringManagers.dat";

    @FXML
    private TextField managerIdField;

    @FXML
    private TextField managerNameField;

    @FXML
    private TextField emailField;

    @FXML
    private TextField phoneNumberField;

    @FXML
    private TableView<CateringManager> managerTable;

    private final ObservableList<CateringManager> managerList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        if (managerTable != null) {
            managerTable.setItems(managerList);
        }

        loadManagers();
    }

    @FXML
    public void addManager() {
        String id = managerIdField.getText().trim();
        String name = managerNameField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneNumberField.getText().trim();

        if (id.isEmpty() || name.isEmpty()
                || email.isEmpty() || phone.isEmpty()) {
            showAlert("Please fill in all fields.");
            return;
        }

        CateringManager manager =
                new CateringManager(id, name, email, phone);

        managerList.add(manager);
        saveManagers();
        clearFields();

        showAlert("Manager added successfully.");
    }

    @FXML
    public void saveManagers() {
        BinaryFileManager.saveList(FILE_NAME, managerList);
    }

    @FXML
    public void loadManagers() {
        managerList.clear();

        managerList.addAll(
                BinaryFileManager.<CateringManager>loadList(FILE_NAME)
        );
    }

    @FXML
    public void deleteManager() {
        CateringManager selected =
                managerTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Please select a manager to delete.");
            return;
        }

        managerList.remove(selected);
        saveManagers();

        showAlert("Manager deleted successfully.");
    }

    private void clearFields() {
        managerIdField.clear();
        managerNameField.clear();
        emailField.clear();
        phoneNumberField.clear();
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}