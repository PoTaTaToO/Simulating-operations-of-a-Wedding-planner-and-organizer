
package com.example.final_project_draft;

import com.example.final_project_draft.Util.BinaryFileManager;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class CateringRequestController {

    private static final String FILE_NAME = "cateringRequests.dat";

    @FXML
    private TextField requestIdField;

    @FXML
    private TextField customerNameField;

    @FXML
    private TextField packageNameField;

    @FXML
    private TextField actionField;

    @FXML
    private TextField actionDateField;

    @FXML
    private TextField remarksField;

    @FXML
    private TableView<CateringRequestAction> requestTable;

    private final ObservableList<CateringRequestAction> requestList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        if (requestTable != null) {
            requestTable.setItems(requestList);
        }

        loadRequests();
    }

    @FXML
    public void addRequest() {
        String id = requestIdField.getText().trim();
        String name = customerNameField.getText().trim();
        String packageName = packageNameField.getText().trim();
        String action = actionField.getText().trim();
        String date = actionDateField.getText().trim();
        String remarks = remarksField.getText().trim();

        if (id.isEmpty() || name.isEmpty() || packageName.isEmpty()
                || action.isEmpty() || date.isEmpty()) {

            showAlert("Please fill in all required fields.");
            return;
        }

        CateringRequestAction request = new CateringRequestAction(
                id, name, packageName, action, date, remarks
        );

        requestList.add(request);
        saveRequests();
        clearFields();

        showAlert("Catering request added successfully.");
    }

    @FXML
    public void loadRequests() {
        requestList.clear();

        requestList.addAll(
                BinaryFileManager.<CateringRequestAction>loadList(FILE_NAME)
        );
    }

    @FXML
    public void saveRequests() {
        BinaryFileManager.saveList(FILE_NAME, requestList);
    }

    @FXML
    public void deleteRequest() {
        if (requestTable == null) {
            return;
        }

        CateringRequestAction selected =
                requestTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Please select a request to delete.");
            return;
        }

        requestList.remove(selected);
        saveRequests();

        showAlert("Request deleted successfully.");
    }

    private void clearFields() {
        requestIdField.clear();
        customerNameField.clear();
        packageNameField.clear();
        actionField.clear();
        actionDateField.clear();
        remarksField.clear();
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}

