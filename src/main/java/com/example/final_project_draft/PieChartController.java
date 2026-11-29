package com.example.final_project_draft;

import javafx.fxml.FXML;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Label;

public class PieChartController {

    @FXML
    private PieChart pieChart;

    @FXML
    private Label chartTitleLabel;

    @FXML
    public void initialize() {
        if (pieChart == null) {
            return;
        }

        pieChart.getData().clear();

        PieChart.Data indoorData =
                new PieChart.Data("Indoor Venues", 40);

        PieChart.Data outdoorData =
                new PieChart.Data("Outdoor Venues", 30);

        PieChart.Data premiumData =
                new PieChart.Data("Premium Packages", 20);

        PieChart.Data basicData =
                new PieChart.Data("Basic Packages", 10);

        pieChart.getData().addAll(
                indoorData,
                outdoorData,
                premiumData,
                basicData
        );

        pieChart.setTitle("Catering Management Overview");
        pieChart.setLegendVisible(true);
        pieChart.setLabelsVisible(true);

        if (chartTitleLabel != null) {
            chartTitleLabel.setText("Catering Management Overview");
        }
    }
}