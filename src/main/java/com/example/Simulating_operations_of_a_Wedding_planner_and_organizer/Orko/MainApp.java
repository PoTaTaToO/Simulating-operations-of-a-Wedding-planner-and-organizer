package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class MainApp extends Application {

    private static Stage primaryStage;

    @Override
    public void start(Stage stage) throws IOException {

        primaryStage = stage;

        showLoginScreen();

        primaryStage.setTitle("Wedding Planner - Login");
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    // Open Login Screen
    public static void showLoginScreen() throws IOException {

        URL fxmlLocation = MainApp.class.getResource(
                "/com/example/Simulating_operations_of_a_Wedding_planner_and_organizer/Orko/LoginView.fxml"
        );

        if (fxmlLocation == null) {
            throw new IOException("LoginView.fxml not found!");
        }

        FXMLLoader loader = new FXMLLoader(fxmlLocation);
        Parent root = loader.load();

        Scene scene = new Scene(root, 500, 450);

        primaryStage.setScene(scene);
        primaryStage.setTitle("Wedding Planner - Login");
    }

    // Open Signup Screen
    public static void showSignupScreen() throws IOException {

        URL fxmlLocation = MainApp.class.getResource(
                "/com/example/Simulating_operations_of_a_Wedding_planner_and_organizer/Orko/SignupView.fxml"
        );

        if (fxmlLocation == null) {
            throw new IOException("SignupView.fxml not found!");
        }

        FXMLLoader loader = new FXMLLoader(fxmlLocation);
        Parent root = loader.load();

        Scene scene = new Scene(root, 500, 550);

        primaryStage.setScene(scene);
        primaryStage.setTitle("Wedding Planner - Signup");
    }

    public static Stage getPrimaryStage() {
        return primaryStage;
    }

    public static void main(String[] args) {
        launch(args);
    }
}