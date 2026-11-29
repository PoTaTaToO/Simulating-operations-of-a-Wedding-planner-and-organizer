
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko.util.BinaryFileManager;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.chart.PieChart;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WeddingReportController {

    @FXML private ComboBox<Integer> eventComboBox;

    @FXML private TableView<ReportRow> reportTable;

    @FXML private TableColumn<ReportRow, String> eventIdColumn;
    @FXML private TableColumn<ReportRow, String> eventNameColumn;
    @FXML private TableColumn<ReportRow, String> recordTypeColumn;
    @FXML private TableColumn<ReportRow, String> categoryColumn;
    @FXML private TableColumn<ReportRow, String> descriptionColumn;
    @FXML private TableColumn<ReportRow, String> amountColumn;
    @FXML private TableColumn<ReportRow, String> dateColumn;

    @FXML private PieChart expensePieChart;

    @FXML private Label budgetLabel;
    @FXML private Label expenseLabel;
    @FXML private Label remainingLabel;
    @FXML private Label messageLabel;

    private static final String EVENT_FILE =
            "data/wedding_events.dat";

    private static final String REPORT_FILE =
            "data/wedding_report.dat";

    private final ObservableList<ReportRow> reportRows =
            FXCollections.observableArrayList();

    private List<WeddingEvent> weddingEvents =
            new ArrayList<>();

    private WeddingEvent selectedEvent;

    @FXML
    public void initialize() {

        eventIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("eventId"));

        eventNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("eventName"));

        recordTypeColumn.setCellValueFactory(
                new PropertyValueFactory<>("recordType"));

        categoryColumn.setCellValueFactory(
                new PropertyValueFactory<>("category"));

        descriptionColumn.setCellValueFactory(
                new PropertyValueFactory<>("description"));

        amountColumn.setCellValueFactory(
                new PropertyValueFactory<>("amount"));

        dateColumn.setCellValueFactory(
                new PropertyValueFactory<>("date"));

        reportTable.setItems(reportRows);

        loadAvailableEvents();
    }

    private void loadAvailableEvents() {

        try {
            File file = new File(EVENT_FILE);

            if (!file.exists()) {
                showMessage("Wedding event file not found.");
                return;
            }

            List<?> loaded =
                    BinaryFileManager.loadList(EVENT_FILE);

            weddingEvents = new ArrayList<>();

            if (loaded != null) {
                for (Object object : loaded) {
                    if (object instanceof WeddingEvent) {
                        weddingEvents.add((WeddingEvent) object);
                    }
                }
            }

            eventComboBox.getItems().clear();

            for (WeddingEvent event : weddingEvents) {
                eventComboBox.getItems().add(event.getEventId());
            }

            if (!eventComboBox.getItems().isEmpty()) {
                eventComboBox.getSelectionModel().selectFirst();
                handleLoadData();
            } else {
                showMessage("No wedding events are available.");
            }

        } catch (Exception e) {
            showMessage("Could not load events: " + e.getMessage());
        }
    }

    @FXML
    public void handleLoadData() {

        Integer selectedId = eventComboBox.getValue();

        if (selectedId == null) {
            showMessage("Please select a wedding event.");
            return;
        }

        try {
            // Read the latest event data from binary file.
            List<?> loaded =
                    BinaryFileManager.loadList(EVENT_FILE);

            selectedEvent = null;

            if (loaded != null) {
                for (Object object : loaded) {
                    if (object instanceof WeddingEvent) {
                        WeddingEvent event = (WeddingEvent) object;

                        if (event.getEventId() == selectedId) {
                            selectedEvent = event;
                            break;
                        }
                    }
                }
            }

            if (selectedEvent == null) {
                showMessage("Selected wedding event was not found.");
                return;
            }

            displayReportData();
            showMessage("Event and expense data loaded successfully.");

        } catch (Exception e) {
            showMessage("Could not load report data: " + e.getMessage());
        }
    }

    private void displayReportData() {

        reportRows.clear();

        // Add main event information.
        reportRows.add(new ReportRow(
                String.valueOf(selectedEvent.getEventId()),
                selectedEvent.getEventName(),
                "Wedding Event",
                "-",
                "Location: " + selectedEvent.getLocation(),
                "0.00",
                selectedEvent.getEventDate()
        ));

        // Add expense information.
        if (selectedEvent.getExpenses() != null) {

            for (Expense expense : selectedEvent.getExpenses()) {

                reportRows.add(new ReportRow(
                        String.valueOf(selectedEvent.getEventId()),
                        selectedEvent.getEventName(),
                        "Expense",
                        expense.getCategory(),
                        expense.getDescription(),
                        String.format("%.2f", expense.getAmount()),
                        expense.getExpenseDate()
                ));
            }
        }

        reportTable.refresh();

        double budget = selectedEvent.getEventBudget();
        double totalExpense = 0;

        if (selectedEvent.getExpenses() != null) {
            for (Expense expense : selectedEvent.getExpenses()) {
                totalExpense += expense.calculateCost();
            }
        }

        double remaining = budget - totalExpense;

        budgetLabel.setText(String.format("Total Budget: %.2f", budget));
        expenseLabel.setText(String.format("Total Expense: %.2f", totalExpense));
        remainingLabel.setText(String.format("Remaining Budget: %.2f", remaining));

        createExpensePieChart();
    }

    @FXML
    public void handleGeneratePieChart() {

        if (selectedEvent == null) {
            showMessage("Please load an event first.");
            return;
        }

        createExpensePieChart();
        showMessage("Expense PieChart generated successfully.");
    }

    private void createExpensePieChart() {

        expensePieChart.getData().clear();

        if (selectedEvent == null ||
                selectedEvent.getExpenses() == null) {
            return;
        }

        Map<String, Double> categoryTotals = new HashMap<>();

        for (Expense expense : selectedEvent.getExpenses()) {

            String category = expense.getCategory();

            if (category == null || category.trim().isEmpty()) {
                category = "Other";
            }

            double amount = expense.calculateCost();

            categoryTotals.put(
                    category,
                    categoryTotals.getOrDefault(category, 0.0) + amount
            );
        }

        for (Map.Entry<String, Double> entry :
                categoryTotals.entrySet()) {

            PieChart.Data slice = new PieChart.Data(
                    entry.getKey() + " (" +
                            String.format("%.2f", entry.getValue()) + ")",
                    entry.getValue()
            );

            expensePieChart.getData().add(slice);
        }

        expensePieChart.setTitle("Category-wise Expense Distribution");
        expensePieChart.setLegendVisible(true);
    }

    @FXML
    public void handleSaveReport() {

        if (selectedEvent == null) {
            showMessage("Please load an event before saving the report.");
            return;
        }

        try {
            File folder = new File("data");

            if (!folder.exists()) {
                folder.mkdirs();
            }

            List<String> reportData = new ArrayList<>();

            reportData.add("WEDDING EVENT REPORT");
            reportData.add("Event ID: " + selectedEvent.getEventId());
            reportData.add("Event Name: " + selectedEvent.getEventName());
            reportData.add("Event Date: " + selectedEvent.getEventDate());
            reportData.add("Location: " + selectedEvent.getLocation());
            reportData.add("Total Budget: " + selectedEvent.getEventBudget());

            double totalExpense = 0;

            reportData.add("EXPENSE DETAILS");

            if (selectedEvent.getExpenses() != null) {

                for (Expense expense : selectedEvent.getExpenses()) {

                    double cost = expense.calculateCost();
                    totalExpense += cost;

                    reportData.add(
                            expense.getCategory() + " | " +
                                    expense.getDescription() + " | " +
                                    cost + " | " +
                                    expense.getExpenseDate()
                    );
                }
            }

            reportData.add("Total Expense: " + totalExpense);
            reportData.add(
                    "Remaining Budget: " +
                            (selectedEvent.getEventBudget() - totalExpense)
            );

            BinaryFileManager.saveObject(REPORT_FILE, (Serializable) reportData);

            showMessage("Report saved to data/wedding_report.dat");

        } catch (Exception e) {
            showMessage("Could not save report: " + e.getMessage());
        }
    }

    @FXML
    public void handleRefresh() {
        loadAvailableEvents();
    }

    private void showMessage(String message) {
        messageLabel.setText(message);
    }

    // TableView row model.
    public static class ReportRow {

        private final String eventId;
        private final String eventName;
        private final String recordType;
        private final String category;
        private final String description;
        private final String amount;
        private final String date;

        public ReportRow(
                String eventId,
                String eventName,
                String recordType,
                String category,
                String description,
                String amount,
                String date) {

            this.eventId = eventId;
            this.eventName = eventName;
            this.recordType = recordType;
            this.category = category;
            this.description = description;
            this.amount = amount;
            this.date = date;
        }

        public String getEventId() {
            return eventId;
        }

        public String getEventName() {
            return eventName;
        }

        public String getRecordType() {
            return recordType;
        }

        public String getCategory() {
            return category;
        }

        public String getDescription() {
            return description;
        }

        public String getAmount() {
            return amount;
        }

        public String getDate() {
            return date;
        }
    }
}
