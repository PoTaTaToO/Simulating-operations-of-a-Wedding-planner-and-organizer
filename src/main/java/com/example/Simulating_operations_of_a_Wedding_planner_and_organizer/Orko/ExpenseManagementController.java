
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko.util.BinaryFileManager;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ExpenseManagementController {

    @FXML private TextField categoryField;
    @FXML private TextField amountField;
    @FXML private TextField descriptionField;
    @FXML private DatePicker expenseDatePicker;

    @FXML private TableView<Expense> expenseTable;
    @FXML private TableColumn<Expense, Integer> expenseIdColumn;
    @FXML private TableColumn<Expense, String> categoryColumn;
    @FXML private TableColumn<Expense, Double> amountColumn;
    @FXML private TableColumn<Expense, String> dateColumn;
    @FXML private TableColumn<Expense, String> descriptionColumn;

    @FXML private Label totalBudgetLabel;
    @FXML private Label totalExpenseLabel;
    @FXML private Label remainingBudgetLabel;
    @FXML private Label messageLabel;

    private WeddingEvent currentEvent;

    private final ObservableList<Expense> expenseList =
            FXCollections.observableArrayList();

    private static final String EVENT_FILE =
            "data/wedding_events.dat";

    @FXML
    public void initialize() {

        expenseIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("expenseId"));

        categoryColumn.setCellValueFactory(
                new PropertyValueFactory<>("category"));

        amountColumn.setCellValueFactory(
                new PropertyValueFactory<>("amount"));

        dateColumn.setCellValueFactory(
                new PropertyValueFactory<>("expenseDate"));

        descriptionColumn.setCellValueFactory(
                new PropertyValueFactory<>("description"));

        expenseTable.setItems(expenseList);

        expenseDatePicker.setValue(LocalDate.now());
    }

    public void setWeddingEvent(WeddingEvent event) {
        currentEvent = event;
        loadExpenses();
    }

    @FXML
    public void handleAddExpense() {

        if (currentEvent == null) {
            showMessage("No wedding event selected.");
            return;
        }

        try {
            String category = categoryField.getText().trim();
            String description = descriptionField.getText().trim();

            if (category.isEmpty() ||
                    amountField.getText().trim().isEmpty() ||
                    expenseDatePicker.getValue() == null) {

                showMessage("Please fill in category, amount and date.");
                return;
            }

            double amount =
                    Double.parseDouble(amountField.getText().trim());

            if (amount <= 0) {
                showMessage("Expense amount must be positive.");
                return;
            }

            int expenseId = 1;

            for (Expense expense : currentEvent.getExpenses()) {
                expenseId = Math.max(
                        expenseId, expense.getExpenseId() + 1);
            }

            Expense expense = new Expense(
                    expenseId,
                    category,
                    amount,
                    description,
                    expenseDatePicker.getValue().toString()
            );

            if (!expense.validateExpense()) {
                showMessage("Invalid expense details.");
                return;
            }

            currentEvent.addExpense(expense);
            saveCurrentEvent();

            clearFields();
            loadExpenses();

            showMessage("Expense added successfully.");

        } catch (NumberFormatException e) {
            showMessage("Please enter a valid amount.");

        } catch (Exception e) {
            showMessage("Could not add expense: " + e.getMessage());
        }
    }

    @FXML
    public void handleDeleteExpense() {

        if (currentEvent == null) {
            showMessage("No wedding event selected.");
            return;
        }

        Expense selected =
                expenseTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showMessage("Please select an expense.");
            return;
        }

        try {
            // Fixed: Passing Expense object instead of int
            currentEvent.removeExpense(selected);

            saveCurrentEvent();
            loadExpenses();

            showMessage("Expense deleted successfully.");

        } catch (Exception e) {
            showMessage("Could not delete expense: " + e.getMessage());
        }
    }

    @FXML
    public void handleRefresh() {
        loadExpenses();
    }

    private void loadExpenses() {

        expenseList.clear();

        if (currentEvent != null &&
                currentEvent.getExpenses() != null) {

            expenseList.addAll(currentEvent.getExpenses());
        }

        updateBudgetSummary();
    }

    private void updateBudgetSummary() {

        if (currentEvent == null) {
            return;
        }

        double total = 0;

        for (Expense expense : expenseList) {
            total += expense.calculateCost();
        }

        double budget = currentEvent.getEventBudget();
        double remaining = budget - total;

        totalBudgetLabel.setText(
                String.format("Total Budget: %.2f", budget));

        totalExpenseLabel.setText(
                String.format("Total Expense: %.2f", total));

        remainingBudgetLabel.setText(
                String.format("Remaining Budget: %.2f", remaining));
    }

    private void saveCurrentEvent() throws Exception {

        File file = new File(EVENT_FILE);
        File parent = file.getParentFile();

        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }

        List<WeddingEvent> events =
                BinaryFileManager.loadList(EVENT_FILE);

        if (events == null) {
            events = new ArrayList<>();
        }

        boolean replaced = false;

        for (int i = 0; i < events.size(); i++) {

            if (events.get(i).getEventId()
                    == currentEvent.getEventId()) {

                events.set(i, currentEvent);
                replaced = true;
                break;
            }
        }

        if (!replaced) {
            events.add(currentEvent);
        }

        BinaryFileManager.saveList(EVENT_FILE, events);
    }

    private void clearFields() {

        categoryField.clear();
        amountField.clear();
        descriptionField.clear();

        expenseDatePicker.setValue(LocalDate.now());
    }

    private void showMessage(String message) {
        messageLabel.setText(message);
    }
}
