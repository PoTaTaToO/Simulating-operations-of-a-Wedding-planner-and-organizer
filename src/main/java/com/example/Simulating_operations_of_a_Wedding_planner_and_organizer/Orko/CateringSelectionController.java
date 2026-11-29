
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class CateringSelectionController {

    @FXML private ComboBox<CateringPackage> cateringComboBox;
    @FXML private TextField guestCountField;
    @FXML private TextField specialFoodField;
    @FXML private Label packageDetailsLabel;
    @FXML private Label messageLabel;

    private WeddingPlan currentPlan;



    @FXML
    public void initialize() {

        cateringComboBox.setItems(
                FXCollections.observableArrayList(
                        new CateringPackage(
                                1, "Standard Catering",
                                50, 300, 500, ""
                        ),
                        new CateringPackage(
                                2, "Premium Catering",
                                50, 500, 850, ""
                        ),
                        new CateringPackage(
                                3, "Luxury Catering",
                                100, 1000, 1200, ""
                        )
                )
        );

        cateringComboBox.setCellFactory(list -> new javafx.scene.control.ListCell<>() {
            @Override
            protected void updateItem(CateringPackage item, boolean empty) {
                super.updateItem(item, empty);

                setText(empty || item == null
                        ? null
                        : item.getPackageName());
            }
        });

        cateringComboBox.setButtonCell(
                new javafx.scene.control.ListCell<>() {
                    @Override
                    protected void updateItem(CateringPackage item, boolean empty) {
                        super.updateItem(item, empty);

                        setText(empty || item == null
                                ? "Select Catering Package"
                                : item.getPackageName());
                    }
                }
        );

        cateringComboBox.setOnAction(event -> displayPackageDetails());
    }

    public void setWeddingPlan(WeddingPlan plan) {

        currentPlan = plan;

        if (currentPlan != null) {
            guestCountField.setText(
                    String.valueOf(currentPlan.getExpectedGuests()));
        }
    }

    private void displayPackageDetails() {

        CateringPackage selected = cateringComboBox.getValue();

        if (selected == null) {
            return;
        }

        packageDetailsLabel.setText(
                "Package: " + selected.getPackageName()
                        + "\nMinimum Guests: " + selected.getMinimumGuests()
                        + "\nMaximum Guests: " + selected.getMaximumGuests()
                        + "\nCost Per Guest: " + selected.getCostPerGuest()
        );
    }

    @FXML
    public void handleSelectCatering() {

        if (currentPlan == null) {
            showMessage("No wedding plan is loaded.");
            return;
        }

        CateringPackage selected = cateringComboBox.getValue();

        if (selected == null) {
            showMessage("Please select a catering package.");
            return;
        }

        try {
            int guests = Integer.parseInt(guestCountField.getText().trim());

            if (!selected.isGuestCountValid(guests)) {
                showMessage("Guest count is outside this package's range.");
                return;
            }

            if (guests != currentPlan.getExpectedGuests()) {
                showMessage("Guest count does not match the wedding plan.");
                return;
            }

            selected.updateSpecialFoodRequirements(
                    specialFoodField.getText().trim());

            currentPlan.selectCateringPackage(selected);

            ClientDataManager.saveWeddingPlan(currentPlan);

            showMessage("Catering package selected and saved.");

        } catch (NumberFormatException e) {
            showMessage("Enter a valid guest count.");
        } catch (Exception e) {
            showMessage("Could not save catering selection: " + e.getMessage());
        }
    }

    private void showMessage(String message) {
        messageLabel.setText(message);
    }
}
