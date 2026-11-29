
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class DecorationSelectionController {

    @FXML private ComboBox<String> decorationComboBox;
    @FXML private TextField specialRequirementsField;
    @FXML private Label selectedOptionsLabel;
    @FXML private Label totalCostLabel;
    @FXML private Label messageLabel;

    private WeddingPlan currentPlan;
    private DecorationPackage currentPackage;

    private int nextOptionId = 1;

    @FXML
    public void initialize() {

        decorationComboBox.setItems(
                FXCollections.observableArrayList(
                        "Stage Decoration",
                        "Floral Decoration",
                        "Lighting Decoration",
                        "Entrance Decoration",
                        "Table Decoration"
                )
        );

        createDecorationPackage();
    }

    public void setWeddingPlan(WeddingPlan plan) {

        currentPlan = plan;

        if (currentPlan != null) {
            showCurrentSelection();
        }
    }

    private void createDecorationPackage() {

        currentPackage = new DecorationPackage(
                (int) (System.currentTimeMillis() % 1000000000),
                "Custom Wedding Decoration"
        );
    }

    @FXML
    public void handleAddDecorationOption() {

        if (currentPlan == null) {
            showMessage("No wedding plan is loaded.");
            return;
        }

        String selectedName = decorationComboBox.getValue();

        if (selectedName == null || selectedName.trim().isEmpty()) {
            showMessage("Please select a decoration option.");
            return;
        }

        double cost = getDecorationCost(selectedName);

        DecorationOption option = new DecorationOption(
                nextOptionId++,
                selectedName,
                "Selected decoration option",
                cost
        );

        option.selectOption();
        currentPackage.addDecorationOption(option);

        refreshSelectionDetails();

        showMessage(selectedName + " added successfully.");
    }

    private double getDecorationCost(String optionName) {

        switch (optionName) {
            case "Stage Decoration":
                return 25000;

            case "Floral Decoration":
                return 18000;

            case "Lighting Decoration":
                return 15000;

            case "Entrance Decoration":
                return 12000;

            case "Table Decoration":
                return 10000;

            default:
                return 0;
        }
    }

    @FXML
    public void handleSaveDecoration() {

        if (currentPlan == null) {
            showMessage("No wedding plan is loaded.");
            return;
        }

        if (currentPackage.getDecorationOptions().isEmpty()) {
            showMessage("Please add at least one decoration option.");
            return;
        }

        try {
            currentPackage.setSpecialRequirements(
                    specialRequirementsField.getText().trim());

            currentPlan.selectDecorationPackage(currentPackage);

            ClientDataManager.saveWeddingPlan(currentPlan);

            showMessage("Decoration package saved successfully.");

        } catch (Exception e) {
            showMessage("Could not save decoration: " + e.getMessage());
        }
    }

    private void refreshSelectionDetails() {

        StringBuilder details = new StringBuilder();

        for (DecorationOption option :
                currentPackage.getDecorationOptions()) {

            details.append(option.getOptionName())
                    .append(" - ")
                    .append(option.getOptionCost())
                    .append("\n");
        }

        selectedOptionsLabel.setText(details.toString());

        totalCostLabel.setText(
                "Total Decoration Cost: " +
                        currentPackage.calculateTotalCost()
        );
    }

    private void showCurrentSelection() {

        if (currentPlan.getDecorationPackage() != null) {
            currentPackage = currentPlan.getDecorationPackage();

            refreshSelectionDetails();

            specialRequirementsField.setText(
                    currentPackage.getSpecialRequirements());
        }
    }

    private void showMessage(String message) {
        messageLabel.setText(message);
    }
}
