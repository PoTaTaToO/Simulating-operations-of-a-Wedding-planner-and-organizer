
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import java.io.Serializable;

public class DecorationOption implements Serializable {

    private static final long serialVersionUID = 1L;

    private int optionId;
    private String optionName;
    private String description;
    private double optionCost;
    private boolean selected;

    public DecorationOption(int optionId, String optionName,
                            String description, double optionCost) {

        this.optionId = optionId;
        this.optionName = optionName;
        this.description = description;
        this.optionCost = optionCost;
        this.selected = false;
    }

    // Validate decoration option
    public boolean validateOption() {

        return optionId > 0
                && optionName != null
                && !optionName.trim().isEmpty()
                && optionCost >= 0;
    }

    // Select this decoration option
    public void selectOption() {
        selected = true;
    }

    // Deselect this decoration option
    public void deselectOption() {
        selected = false;
    }

    // Display option details
    public String displayOption() {

        return "Option ID: " + optionId
                + "\nOption Name: " + optionName
                + "\nDescription: " + description
                + "\nOption Cost: " + optionCost
                + "\nSelected: " + selected;
    }

    // Getters and setters
    public int getOptionId() {
        return optionId;
    }

    public void setOptionId(int optionId) {
        this.optionId = optionId;
    }

    public String getOptionName() {
        return optionName;
    }

    public void setOptionName(String optionName) {
        this.optionName = optionName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getOptionCost() {
        return optionCost;
    }

    public void setOptionCost(double optionCost) {
        if (optionCost < 0) {
            throw new IllegalArgumentException(
                    "Option cost cannot be negative."
            );
        }
        this.optionCost = optionCost;
    }

    public boolean isSelected() {
        return selected;
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
    }
}
