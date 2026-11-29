package com.example.final_project_draft;

import javafx.scene.chart.PieChart;
import javafx.scene.layout.BorderPane;

public class PieChartPanel extends BorderPane {

    private final PieChart pieChart;

    public PieChartPanel() {
        pieChart = new PieChart();

        pieChart.setTitle("Catering Management Overview");
        pieChart.setLegendVisible(true);
        pieChart.setLabelsVisible(true);

        setCenter(pieChart);
        setPrefSize(500, 400);

        loadChartData();
    }

    private void loadChartData() {
        pieChart.getData().clear();

        pieChart.getData().addAll(
                new PieChart.Data("Indoor Venues", 40),
                new PieChart.Data("Outdoor Venues", 30),
                new PieChart.Data("Premium Packages", 20),
                new PieChart.Data("Basic Packages", 10)
        );
    }

    public PieChart getPieChart() {
        return pieChart;
    }

    public void updateChartData(double indoor, double outdoor,
                                double premium, double basic) {
        pieChart.getData().clear();

        pieChart.getData().addAll(
                new PieChart.Data("Indoor Venues", indoor),
                new PieChart.Data("Outdoor Venues", outdoor),
                new PieChart.Data("Premium Packages", premium),
                new PieChart.Data("Basic Packages", basic)
        );
    }
}
