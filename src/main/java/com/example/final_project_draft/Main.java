
package com.example.final_project_draft;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        try {

            URL loginResource = getClass().getResource("loginView.fxml");

            if (loginResource == null) {
                throw new IOException(
                        "loginView.fxml was not found in the resources folder."
                );
            }

            FXMLLoader loader = new FXMLLoader(loginResource);
            Parent root = loader.load();

            Scene scene = new Scene(root);

            stage.setTitle("Event Management System");
            stage.setScene(scene);
            stage.setResizable(false);
            stage.centerOnScreen();
            stage.show();

        } catch (IOException | RuntimeException e) {

            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setTitle("Application Startup Error");
            alert.setHeaderText("Unable to start the application.");
            alert.setContentText(e.getMessage());

            alert.showAndWait();
            System.out.println(",");

            e.printStackTrace();
        }
    }



    public static void main(String[] args) {
        launch(args);
    }
}