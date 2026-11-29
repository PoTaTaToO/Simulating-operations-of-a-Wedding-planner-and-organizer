
package com.example.final_project_draft;

import com.example.final_project_draft.Util.BinaryFileManager;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class SignupController {

    @FXML
    private TextField usernameField;

    @FXML
    private TextField emailField;

    @FXML
    private TextField idField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private PasswordField confirmPasswordField;

    @FXML
    private ComboBox<String> roleComboBox;

    @FXML
    private Label messageLabel;

    @FXML
    public void initialize() {

        roleComboBox.setItems(
                FXCollections.observableArrayList(
                        "Venue Manager",
                        "Catering Manager"
                )
        );
    }

    @FXML
    private void handleSignup() {

        String fullName = usernameField.getText().trim();
        String email = emailField.getText().trim();
        String userId = idField.getText().trim();
        String password = passwordField.getText();
        String confirmPassword = confirmPasswordField.getText();
        String role = roleComboBox.getValue();

        if (fullName.isEmpty()
                || email.isEmpty()
                || userId.isEmpty()
                || password.isEmpty()
                || confirmPassword.isEmpty()
                || role == null) {

            showMessage("Please fill in all fields.");
            return;
        }

        if (!email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

            showMessage("Please enter a valid email address.");
            return;
        }

        if (userId.length() < 4) {

            showMessage("User ID must contain at least 4 characters.");
            return;
        }

        if (password.length() < 6) {

            showMessage("Password must contain at least 6 characters.");
            return;
        }

        if (!password.equals(confirmPassword)) {

            showMessage("Passwords do not match.");
            return;
        }

        User newUser = new User(
                fullName,
                email,
                userId,
                password,
                role
        );

        boolean registered =
                BinaryFileManager.registerUser(newUser);

        if (registered) {

            showAlert(
                    Alert.AlertType.INFORMATION,
                    "Account created successfully! Please login."
            );

            openLoginPage();

        } else {

            showMessage(
                    "Email or User ID already exists, or registration failed."
            );
        }
    }

    @FXML
    private void handleLogin() {

        openLoginPage();
    }

    private void openLoginPage() {

        try {

            URL resource = getClass().getResource("loginView.fxml");

            if (resource == null) {
                throw new IOException("loginView.fxml not found.");
            }

            FXMLLoader loader = new FXMLLoader(resource);
            Parent root = loader.load();

            Stage stage = (Stage) usernameField
                    .getScene()
                    .getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle("Login");
            stage.show();

        } catch (IOException | RuntimeException e) {

            showAlert(
                    Alert.AlertType.ERROR,
                    "Unable to open Login Page.\n" + e.getMessage()
            );
        }
    }

    private void showMessage(String message) {

        if (messageLabel != null) {
            messageLabel.setText(message);
        }
    }

    private void showAlert(
            Alert.AlertType type,
            String message) {

        Alert alert = new Alert(type);
        alert.setTitle("Signup");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
