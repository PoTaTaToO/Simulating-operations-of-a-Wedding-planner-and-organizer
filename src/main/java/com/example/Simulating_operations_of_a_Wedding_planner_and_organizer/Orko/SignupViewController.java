
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.IOException;

public class SignupViewController {

    @FXML
    private TextField usernameField;

    @FXML
    private TextField emailField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private ComboBox<String> roleComboBox;

    @FXML
    private Label messageLabel;

    @FXML
    public void initialize() {
        roleComboBox.getItems().setAll("Planner", "Client");
        roleComboBox.setPromptText("Select Role");
    }

    @FXML
    private void handleSignup() {

        String username = usernameField.getText();
        String email = emailField.getText();
        String password = passwordField.getText();
        String role = roleComboBox.getValue();

        if (username == null || username.trim().isEmpty()
                || email == null || email.trim().isEmpty()
                || password == null || password.isEmpty()
                || role == null) {

            showError("Please fill in all fields.");
            return;
        }

        if (password.length() < 6) {
            showError("Password must contain at least 6 characters.");
            return;
        }

        String result = AccountManager.registerAccount(
                username.trim(),
                email.trim(),
                password,
                role
        );

        if ("SUCCESS".equals(result)) {

            try {
                MainApp.showLoginScreen();

            } catch (IOException e) {
                showError("Account created, but Login screen could not open.");
                e.printStackTrace();
            }

        } else {
            showError(result);
        }
    }

    @FXML
    private void handleGoToLogin() {

        try {
            MainApp.showLoginScreen();

        } catch (IOException e) {
            showError("Unable to open Login screen.");
            e.printStackTrace();
        }
    }

    private void showError(String message) {
        messageLabel.setStyle("-fx-text-fill: red;");
        messageLabel.setText(message);
    }
}
