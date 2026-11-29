package com.example.final_project_draft;

import com.example.final_project_draft.Util.BinaryFileManager;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class MainController {

    @FXML
    private Label welcomeLabel;

    @FXML
    public void initialize() {

        if (welcomeLabel != null) {

            User currentUser = BinaryFileManager.getLoggedInUser();

            if (currentUser != null) {
                welcomeLabel.setText(
                        "Welcome, " + currentUser.getFullName()
                                + " (" + currentUser.getRole() + ")"
                );
            } else {
                welcomeLabel.setText("Welcome!");
            }
        }
    }

    // Catering Manager Navigation

    @FXML
    private void handleCateringDashboard(ActionEvent event) {
        openPage("cateringManagerDashboard.fxml",
                "Catering Manager Dashboard", event);
    }

    @FXML
    private void handleBookingRequests(ActionEvent event) {
        openPage("cateringBookingView.fxml",
                "Catering Booking Management", event);
    }

    @FXML
    private void handleCateringManagement(ActionEvent event) {
        openPage("cateringManagerView.fxml",
                "Catering Management", event);
    }

    @FXML
    private void handleMenuManagement(ActionEvent event) {
        openPage("menuManagementView.fxml",
                "Menu Management", event);
    }

    @FXML
    private void handlePreparationTasks(ActionEvent event) {
        openPage("preparationTaskView.fxml",
                "Preparation Task Management", event);
    }

    // Venue Manager Navigation

    @FXML
    private void handleVenueDashboard(ActionEvent event) {
        openPage("venueManagerDashboard.fxml",
                "Venue Manager Dashboard", event);
    }

    @FXML
    private void handleVenueManagement(ActionEvent event) {
        openPage("venueManagerView.fxml",
                "Venue Management", event);
    }

    @FXML
    private void handleVenueAvailability(ActionEvent event) {
        openPage("venueAvailabilityView.fxml",
                "Venue Availability", event);
    }

    // Reports Navigation

    @FXML
    private void handlePieChart(ActionEvent event) {
        openPage("pieChartView.fxml",
                "Reports and Statistics", event);
    }

    // General Dashboard Navigation

    @FXML
    private void handleMainDashboard(ActionEvent event) {
        openPage("mainView.fxml",
                "Main Dashboard", event);
    }

    // Logout

    @FXML
    private void handleLogout(ActionEvent event) {

        BinaryFileManager.logout();

        openPage("loginView.fxml", "Login", event);
    }

    // Common Page Loader

    private void openPage(
            String fileName,
            String pageTitle,
            ActionEvent event) {

        try {

            URL resource = getClass().getResource(fileName);

            if (resource == null) {
                throw new IOException(
                        "FXML file not found: " + fileName
                );
            }

            FXMLLoader loader = new FXMLLoader(resource);
            Parent root = loader.load();

            Node source = (Node) event.getSource();

            Stage stage = (Stage) source
                    .getScene()
                    .getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle(pageTitle);
            stage.show();

        } catch (IOException | RuntimeException e) {

            showError(
                    "Unable to open " + pageTitle
                            + ".\n\n" + e.getMessage()
            );
        }
    }

    private void showError(String message) {

        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setTitle("Navigation Error");
        alert.setHeaderText("Something went wrong");
        alert.setContentText(message);

        alert.showAndWait();
    }
}