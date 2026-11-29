
package com.example.final_project_draft;

import com.example.final_project_draft.Util.BinaryFileManager;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class LoginController {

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

            showMessage("Please enter your Email/ID and Password.");
            return;
        }

        User user = BinaryFileManager.login(username, password);

        if (user == null) {

            showMessage("Invalid Email/ID or Password.");
            passwordField.clear();
            return;
        }

        String role = user.getRole();

        if ("Venue Manager".equalsIgnoreCase(role)) {

            openPage("venueManagerDashboard.fxml",
                    "Venue Manager Dashboard");

        } else if ("Catering Manager".equalsIgnoreCase(role)) {

            openPage("cateringManagerDashboard.fxml",
                    "Catering Manager Dashboard");

        } else {

            BinaryFileManager.logout();

            showMessage("Invalid user role. Please contact the administrator.");
        }
    }

    @FXML
    private void handleSignup() {

        openPage("signupView.fxml", "Create Account");
    }

    private void openPage(String fileName, String title) {

        try {

            URL resource = getClass().getResource(fileName);

            if (resource == null) {
                throw new IOException(
                        "FXML file not found: " + fileName
                );
            }

            FXMLLoader loader = new FXMLLoader(resource);
            Parent root = loader.load();

            Stage stage = (Stage) usernameField
                    .getScene()
                    .getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle(title);
            stage.show();

        } catch (IOException | RuntimeException e) {

            showError("Unable to open page:\n" + e.getMessage());
        }
    }

    private void showMessage(String message) {

        if (messageLabel != null) {
            messageLabel.setText(message);
        }
    }

    private void showError(String message) {

        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Login Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
