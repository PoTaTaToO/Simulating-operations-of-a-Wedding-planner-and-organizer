
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import java.io.Serializable;
import java.time.LocalDate;

public class Expense implements Serializable {

    private static final long serialVersionUID = 1L;

    private int expenseId;
    private String category;
    private double amount;
    private String description;
    private String expenseDate;

    // Existing constructor
    public Expense(int expenseId, String category, double amount) {
        this(expenseId, category, amount, "", LocalDate.now().toString());
    }

    // Four-parameter constructor
    public Expense(int expenseId, String category,
                   double amount, String description) {

        this(expenseId, category, amount, description,
                LocalDate.now().toString());
    }

    // Full constructor
    public Expense(int expenseId, String category,
                   double amount, String description,
                   String expenseDate) {

        this.expenseId = expenseId;
        this.category = category;
        this.amount = amount;
        this.description = description;
        this.expenseDate = expenseDate;
    }

    // Overridable cost calculation method
    public double calculateCost() {
        return amount;
    }

    // Validate expense information
    public boolean validateExpense() {

        if (category == null || category.trim().isEmpty()) {
            return false;
        }

        if (amount <= 0) {
            return false;
        }

        if (expenseDate == null || expenseDate.trim().isEmpty()) {
            return false;
        }

        try {
            LocalDate.parse(expenseDate);
            return true;

        } catch (Exception e) {
            return false;
        }
    }

    // Display expense information
    public String displayExpense() {

        return "Expense ID: " + expenseId
                + "\nCategory: " + category
                + "\nAmount: " + calculateCost()
                + "\nDescription: " + description
                + "\nDate: " + expenseDate;
    }

    // Getters and setters
    public int getExpenseId() {
        return expenseId;
    }

    public void setExpenseId(int expenseId) {
        this.expenseId = expenseId;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Expense amount must be greater than zero."
            );
        }

        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getExpenseDate() {
        return expenseDate;
    }

    public void setExpenseDate(String expenseDate) {
        this.expenseDate = expenseDate;
    }
}
