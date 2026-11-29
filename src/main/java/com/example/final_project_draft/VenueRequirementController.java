package com.example.final_project_draft;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class VenueRequirementController {

    @FXML
    private TextField requirementIdField;

    @FXML
    private TextField venueIdField;

    @FXML
    private TextField requirementNameField;

    @FXML
    private TextField descriptionField;

    @FXML
    private CheckBox mandatoryCheckBox;

    @FXML
    private TableView<VenueRequirement> requirementTable;

    @FXML
    private TableColumn<VenueRequirement, Integer> requirementIdColumn;

    @FXML
    private TableColumn<VenueRequirement, Integer> venueIdColumn;

    @FXML
    private TableColumn<VenueRequirement, String> requirementNameColumn;

    @FXML
    private TableColumn<VenueRequirement, String> descriptionColumn;

    @FXML
    private TableColumn<VenueRequirement, Boolean> mandatoryColumn;

    private final ObservableList<VenueRequirement> requirementList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        requirementIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("requirementId"));

        venueIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("venueId"));

        requirementNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("requirementName"));

        descriptionColumn.setCellValueFactory(
                new PropertyValueFactory<>("description"));

        mandatoryColumn.setCellValueFactory(
                new PropertyValueFactory<>("mandatory"));

        requirementTable.setItems(requirementList);
    }

    @FXML
    private void handleAddRequirement() {
        try {
            int requirementId = Integer.parseInt(
                    requirementIdField.getText().trim());

            int venueId = Integer.parseInt(
                    venueIdField.getText().trim());

            String requirementName =
                    requirementNameField.getText().trim();

            String description =
                    descriptionField.getText().trim();

            boolean mandatory = mandatoryCheckBox.isSelected();

            if (requirementName.isEmpty()) {
                showAlert("Please enter a requirement name.");
                return;
            }

            if (findRequirement(requirementId) != null) {
                showAlert("Requirement ID already exists.");
                return;
            }

            VenueRequirement requirement = new VenueRequirement(
                    requirementId,
                    venueId,
                    requirementName,
                    description,
                    mandatory
            );

            requirementList.add(requirement);
            clearFields();

        } catch (NumberFormatException e) {
            showAlert("Please enter valid requirement and venue IDs.");
        }
    }

    @FXML
    private void handleUpdateRequirement() {
        try {
            int requirementId = Integer.parseInt(
                    requirementIdField.getText().trim());

            VenueRequirement existing =
                    findRequirement(requirementId);

            if (existing == null) {
                showAlert("Requirement not found.");
                return;
            }

            int venueId = Integer.parseInt(
                    venueIdField.getText().trim());

            String requirementName =
                    requirementNameField.getText().trim();

            String description =
                    descriptionField.getText().trim();

            if (requirementName.isEmpty()) {
                showAlert("Please enter a requirement name.");
                return;
            }

            existing.setVenueId(venueId);
            existing.setRequirementName(requirementName);
            existing.setDescription(description);
            existing.setMandatory(mandatoryCheckBox.isSelected());

            requirementTable.refresh();
            clearFields();

        } catch (NumberFormatException e) {
            showAlert("Please enter valid requirement and venue IDs.");
        }
    }

    @FXML
    private void handleDeleteRequirement() {
        VenueRequirement selected =
                requirementTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Please select a requirement first.");
            return;
        }

        requirementList.remove(selected);
        clearFields();
    }

    @FXML
    private void handleClearFields() {
        clearFields();
    }

    private VenueRequirement findRequirement(int requirementId) {
        for (VenueRequirement requirement : requirementList) {
            if (requirement.getRequirementId() == requirementId) {
                return requirement;
            }
        }

        return null;
    }

    private void clearFields() {
        requirementIdField.clear();
        venueIdField.clear();
        requirementNameField.clear();
        descriptionField.clear();
        mandatoryCheckBox.setSelected(false);
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Venue Requirement");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
