package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class ClientMainApp extends Application {

    @Override
    public void start(Stage stage) throws IOException {

        URL fxmlLocation = getClass().getResource(
                "/com/example/final_project_draft/ClientDashboardView.fxml"
        );

        if (fxmlLocation == null) {
            throw new IOException("ClientDashboardView.fxml not found!");
        }

        Parent root = FXMLLoader.load(fxmlLocation);

        Scene scene = new Scene(root, 950, 700);

        stage.setTitle("Wedding Client Dashboard");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}