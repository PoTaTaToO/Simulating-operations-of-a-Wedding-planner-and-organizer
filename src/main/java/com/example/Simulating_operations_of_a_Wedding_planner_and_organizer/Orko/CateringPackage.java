
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import java.io.Serializable;

public class CateringPackage implements Serializable {

    private static final long serialVersionUID = 1L;

    private int packageId;
    private String packageName;
    private int minimumGuests;
    private int maximumGuests;
    private double costPerGuest;
    private String specialFoodRequirements;

    public CateringPackage(int packageId, String packageName,
                           int minimumGuests, int maximumGuests,
                           double costPerGuest,
                           String specialFoodRequirements) {

        this.packageId = packageId;
        this.packageName = packageName;
        this.minimumGuests = minimumGuests;
        this.maximumGuests = maximumGuests;
        this.costPerGuest = costPerGuest;
        this.specialFoodRequirements = specialFoodRequirements;
    }

    // Validate package information
    public boolean validatePackage() {

        return packageId > 0
                && packageName != null
                && !packageName.trim().isEmpty()
                && minimumGuests > 0
                && maximumGuests >= minimumGuests
                && costPerGuest > 0;
    }

    // Check guest count range
    public boolean isGuestCountValid(int guestCount) {

        return guestCount >= minimumGuests
                && guestCount <= maximumGuests;
    }

    // Calculate catering cost based on guest count
    public double calculateTotalCost(int guestCount) {

        if (!validatePackage()) {
            throw new IllegalStateException(
                    "Invalid catering package."
            );
        }

        if (!isGuestCountValid(guestCount)) {
            throw new IllegalArgumentException(
                    "Guest count is outside the package range."
            );
        }

        return guestCount * costPerGuest;
    }

    // Update special food requirements
    public void updateSpecialFoodRequirements(String requirements) {

        this.specialFoodRequirements =
                requirements == null ? "" : requirements;
    }

    // Display package information
    public String displayPackage() {

        return "Package ID: " + packageId
                + "\nPackage Name: " + packageName
                + "\nMinimum Guests: " + minimumGuests
                + "\nMaximum Guests: " + maximumGuests
                + "\nCost Per Guest: " + costPerGuest
                + "\nSpecial Food Requirements: "
                + specialFoodRequirements;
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

    public int getMinimumGuests() {
        return minimumGuests;
    }

    public void setMinimumGuests(int minimumGuests) {
        this.minimumGuests = minimumGuests;
    }

    public int getMaximumGuests() {
        return maximumGuests;
    }

    public void setMaximumGuests(int maximumGuests) {
        this.maximumGuests = maximumGuests;
    }

    public double getCostPerGuest() {
        return costPerGuest;
    }

    public void setCostPerGuest(double costPerGuest) {
        this.costPerGuest = costPerGuest;
    }

    public String getSpecialFoodRequirements() {
        return specialFoodRequirements;
    }

    public void setSpecialFoodRequirements(String specialFoodRequirements) {
        this.specialFoodRequirements = specialFoodRequirements;
    }
}
