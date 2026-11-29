
package com.example.final_project_draft;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.io.IOException;

public class ReportsController {

    @FXML
    private PieChart bookingPieChart;

    @FXML
    public void initialize() {

        bookingPieChart.setData(
                FXCollections.observableArrayList(
                        new PieChart.Data("Confirmed Bookings", 12),
                        new PieChart.Data("Pending Bookings", 5),
                        new PieChart.Data("Cancelled Bookings", 3)
                )
        );

        bookingPieChart.setTitle("Booking Overview");
        bookingPieChart.setLegendVisible(true);
        bookingPieChart.setLabelsVisible(true);
    }

    @FXML
    private void handleBackToDashboard() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("cateringManagerDashboard.fxml")
            );

            Parent root = loader.load();

            Stage stage = (Stage) bookingPieChart
                    .getScene()
                    .getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle("Catering Manager Dashboard");
            stage.show();

        } catch (IOException | NullPointerException e) {

            showError("Unable to open Catering Dashboard.\n"
                    + e.getMessage());
        }
    }

    private void showError(String message) {

        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Navigation Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
