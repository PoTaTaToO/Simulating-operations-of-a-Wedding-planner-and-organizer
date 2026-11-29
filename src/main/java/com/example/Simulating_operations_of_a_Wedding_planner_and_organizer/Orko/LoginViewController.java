
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class LoginViewController {

    private static final String RESOURCE_PATH =
            "/com/example/Simulating_operations_of_a_Wedding_planner_and_organizer/Orko/";

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label messageLabel;

    @FXML
    private void handleLogin() {

        String username = usernameField.getText().trim();
        String password = passwordField.getText();

        if (username.isEmpty() || password.isEmpty()) {
            messageLabel.setText(
                    "Please enter username and password."
            );
            return;
        }

        try {

            Account account =
                    AccountManager.login(username, password);

            if (account == null) {
                messageLabel.setText(
                        "Invalid username or password."
                );
                return;
            }

            String role = account.getRole();

            if (role == null) {
                messageLabel.setText("User role is missing.");
                return;
            }

            if ("Planner".equalsIgnoreCase(role)) {

                openDashboard(
                        "PlannerDashboardView.fxml",
                        account
                );

            } else if ("Client".equalsIgnoreCase(role)) {

                openDashboard(
                        "ClientDashboardView.fxml",
                        account
                );

            } else {

                messageLabel.setText(
                        "Invalid user role: " + role
                );
            }

        } catch (Exception e) {

            e.printStackTrace();

            messageLabel.setText(
                    "Login failed: " + e.getMessage()
            );
        }
    }

    // DASHBOARD LOADING
    private void openDashboard(
            String dashboardFile,
            Account account
    ) {

        try {

            // STEP 1: Set session BEFORE loading dashboard
            SessionManager.login(account);

            // STEP 2: Find correct FXML
            String path = RESOURCE_PATH + dashboardFile;

            URL resource = getClass().getResource(path);

            if (resource == null) {
                throw new IOException(
                        "FXML file not found: " + path
                );
            }

            // STEP 3: Load dashboard
            FXMLLoader loader = new FXMLLoader(resource);

            Parent root = loader.load();

            // STEP 4: Get current stage
            Stage stage =
                    (Stage) usernameField.getScene().getWindow();

            // STEP 5: Set dashboard scene
            Scene scene = new Scene(root);

            stage.setScene(scene);
            stage.setMaximized(true);
            stage.show();

        } catch (Exception e) {

            System.err.println(
                    "DASHBOARD LOADING ERROR:"
            );

            e.printStackTrace();

            messageLabel.setText(
                    "Unable to open dashboard: "
                            + e.getClass().getSimpleName()
                            + " - "
                            + e.getMessage()
            );
        }
    }

    // SIGNUP NAVIGATION
    @FXML
    private void handleGoToSignup() {

        try {

            String path = RESOURCE_PATH + "SignupView.fxml";

            URL resource = getClass().getResource(path);

            if (resource == null) {
                throw new IOException(
                        "SignupView.fxml not found: " + path
                );
            }

            FXMLLoader loader = new FXMLLoader(resource);

            Parent root = loader.load();

            Stage stage =
                    (Stage) usernameField.getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.setMaximized(false);
            stage.show();

        } catch (Exception e) {

            e.printStackTrace();

            messageLabel.setText(
                    "Unable to open Signup: " + e.getMessage()
            );
        }
    }
}
