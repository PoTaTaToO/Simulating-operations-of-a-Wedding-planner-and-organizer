
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko.util.BinaryFileManager;

import javafx.fxml.FXML;

import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.io.File;

public class ClientRequirementsController {

    @FXML private TextField clientIdField;
    @FXML private TextField clientNameField;
    @FXML private TextField planIdField;

    @FXML private TextArea requirementsArea;
    @FXML private ComboBox<String> reviewStatusComboBox;
    @FXML private TextArea reviewNoteArea;

    @FXML private Label messageLabel;

    private Client currentClient;
    private WeddingPlan currentPlan;

    private static final String CLIENT_FILE =
            "data/current_client.dat";

    private static final String PLAN_FILE =
            "data/wedding_plans.dat";


    @FXML
    public void initialize() {

        reviewStatusComboBox.getItems().setAll(
                "Accepted",
                "Rejected",
                "Discuss"
        );

        loadClientRequirements();
    }


    private void loadClientRequirements() {

        try {

            File clientFile = new File(CLIENT_FILE);

            if (!clientFile.exists()) {

                showMessage(
                        "Client information file was not found."
                );

                return;
            }

            currentClient = (Client)
                    BinaryFileManager.loadObject(CLIENT_FILE);

            if (currentClient == null) {

                showMessage(
                        "No client information available."
                );

                return;
            }

            currentPlan = currentClient.getWeddingPlan();

            if (currentPlan == null) {

                Object storedPlan =
                        BinaryFileManager.loadObject(PLAN_FILE);

                if (storedPlan instanceof WeddingPlan) {

                    currentPlan = (WeddingPlan) storedPlan;
                }
            }

            if (currentPlan == null) {

                showMessage(
                        "No wedding plan found for this client."
                );

                return;
            }

            currentClient.setWeddingPlan(currentPlan);

            displayRequirements();

        } catch (Exception e) {

            showMessage(
                    "Could not load requirements: "
                            + e.getMessage()
            );
        }
    }


    private void displayRequirements() {

        clientIdField.setText(
                String.valueOf(currentClient.getClientId())
        );

        clientNameField.setText(
                currentClient.getClientName()
        );

        planIdField.setText(
                String.valueOf(currentPlan.getPlanId())
        );

        StringBuilder details = new StringBuilder();

        details.append("Wedding Plan Requirements\n\n");

        details.append("Wedding Type: ")
                .append(currentPlan.getWeddingType())
                .append("\n");

        details.append("Wedding Date: ")
                .append(currentPlan.getWeddingDate())
                .append("\n");

        details.append("Expected Guests: ")
                .append(currentPlan.getExpectedGuests())
                .append("\n");

        details.append("Location: ")
                .append(currentPlan.getLocation())
                .append("\n");

        details.append("Preferences: ")
                .append(currentPlan.getPreferences())
                .append("\n");

        details.append("\nCurrent Review Status: ")
                .append(currentPlan.getReviewStatus());

        details.append("\nPlanner Note: ")
                .append(currentPlan.getReviewNote());

        requirementsArea.setText(details.toString());

        String savedStatus = currentPlan.getReviewStatus();

        /*
         * Convert old saved values to the new standard values.
         */

        if ("Accept".equalsIgnoreCase(savedStatus)) {

            savedStatus = "Accepted";

        } else if ("Reject".equalsIgnoreCase(savedStatus)) {

            savedStatus = "Rejected";

        } else if ("Needs Discussion".equalsIgnoreCase(savedStatus)) {

            savedStatus = "Discuss";
        }

        reviewStatusComboBox.setValue(savedStatus);

        reviewNoteArea.setText(
                currentPlan.getReviewNote()
        );
    }


    @FXML
    public void handleSaveReview() {

        if (currentClient == null || currentPlan == null) {

            showMessage(
                    "No client wedding plan is loaded."
            );

            return;
        }

        String selectedStatus =
                reviewStatusComboBox.getValue();

        String note = reviewNoteArea.getText().trim();

        if (selectedStatus == null
                || selectedStatus.trim().isEmpty()) {

            showMessage(
                    "Please select a review decision."
            );

            return;
        }

        try {

            currentPlan.reviewRequirements(
                    selectedStatus,
                    note
            );

            currentClient.setWeddingPlan(currentPlan);

            File folder = new File("data");

            if (!folder.exists()) {
                folder.mkdirs();
            }

            BinaryFileManager.saveObject(
                    PLAN_FILE,
                    currentPlan
            );

            BinaryFileManager.saveObject(
                    CLIENT_FILE,
                    currentClient
            );

            displayRequirements();

            showMessage(
                    "Client requirements review saved successfully."
            );

        } catch (Exception e) {

            showMessage(
                    "Could not save review: "
                            + e.getMessage()
            );
        }
    }


    @FXML
    public void handleRefresh() {

        loadClientRequirements();
    }


    private void showMessage(String message) {

        messageLabel.setText(message);
    }
}
