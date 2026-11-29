
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class DecorationPackage implements Serializable {

    private static final long serialVersionUID = 1L;

    private int packageId;
    private String packageName;
    private String specialRequirements;

    // Composition: package contains decoration options
    private final List<DecorationOption> decorationOptions;

    public DecorationPackage(int packageId, String packageName) {

        this.packageId = packageId;
        this.packageName = packageName;
        this.specialRequirements = "";
        this.decorationOptions = new ArrayList<>();
    }

    // Add a decoration option
    public void addDecorationOption(DecorationOption option) {

        if (option == null || !option.validateOption()) {
            throw new IllegalArgumentException(
                    "Invalid decoration option."
            );
        }

        decorationOptions.add(option);
    }

    // Remove a decoration option
    public boolean removeDecorationOption(int optionId) {

        return decorationOptions.removeIf(
                option -> option.getOptionId() == optionId
        );
    }

    // Select an option using its ID
    public boolean selectOption(int optionId) {

        for (DecorationOption option : decorationOptions) {

            if (option.getOptionId() == optionId) {
                option.selectOption();
                return true;
            }
        }

        return false;
    }

    // Deselect an option using its ID
    public boolean deselectOption(int optionId) {

        for (DecorationOption option : decorationOptions) {

            if (option.getOptionId() == optionId) {
                option.deselectOption();
                return true;
            }
        }

        return false;
    }

    // Calculate the total cost of selected options
    public double calculateTotalCost() {

        double total = 0;

        for (DecorationOption option : decorationOptions) {

            if (option.isSelected()) {
                total += option.getOptionCost();
            }
        }

        return total;
    }

    // Validate package
    public boolean validatePackage() {

        return packageId > 0
                && packageName != null
                && !packageName.trim().isEmpty();
    }

    // Update special requirements
    public void setSpecialRequirements(String requirements) {

        this.specialRequirements =
                requirements == null ? "" : requirements;
    }

    // Display package and its options
    public String displayPackage() {

        StringBuilder details = new StringBuilder();

        details.append("Decoration Package ID: ")
                .append(packageId)
                .append("\nPackage Name: ")
                .append(packageName)
                .append("\nSpecial Requirements: ")
                .append(specialRequirements)
                .append("\nTotal Selected Cost: ")
                .append(calculateTotalCost())
                .append("\n\nDecoration Options:\n");

        for (DecorationOption option : decorationOptions) {
            details.append("\n")
                    .append(option.displayOption())
                    .append("\n--------------------\n");
        }

        return details.toString();
    }

    // Getters and setters
    public int getPackageId() {
        return packageId;
    }

    public void setPackageId(int packageId) {
        this.packageId = packageId;
    }

    public String getPackageName() {
        return packageName;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    public String getSpecialRequirements() {
        return specialRequirements;
    }

    public List<DecorationOption> getDecorationOptions() {
        return new ArrayList<>(decorationOptions);
    }
}
