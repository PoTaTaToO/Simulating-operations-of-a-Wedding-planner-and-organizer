
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import java.io.Serializable;

public class CateringService implements Service, Serializable {

    private static final long serialVersionUID = 1L;

    private int packageId;
    private String packageName;
    private int minimumGuests;
    private int maximumGuests;
    private double costPerGuest;
    private String specialFoodRequirements;

    // Service progress information
    private String progressStatus;
    private String followUpNote;

    public CateringService(int packageId,
                           String packageName,
                           int minimumGuests,
                           int maximumGuests,
                           double costPerGuest,
                           String specialFoodRequirements) {

        this.packageId = packageId;
        this.packageName = packageName;
        this.minimumGuests = minimumGuests;
        this.maximumGuests = maximumGuests;
        this.costPerGuest = costPerGuest;
        this.specialFoodRequirements = specialFoodRequirements;

        this.progressStatus = "Pending";
        this.followUpNote = "";
    }

    @Override
    public String getServiceName() {
        return packageName;
    }

    @Override
    public double getServiceCost() {
        return costPerGuest;
    }

    @Override
    public String displayService() {
        return "Catering Package: " + packageName
                + "\nMinimum Guests: " + minimumGuests
                + "\nMaximum Guests: " + maximumGuests
                + "\nCost Per Guest: " + costPerGuest
                + "\nSpecial Food Requirements: "
                + specialFoodRequirements
                + "\nProgress: " + progressStatus;
    }

    // Service progress methods

    @Override
    public String getProgressStatus() {
        return progressStatus;
    }

    @Override
    public void updateProgress(String status) {

        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Progress status cannot be empty.");
        }

        String value = status.trim();

        if (value.equalsIgnoreCase("Pending")) {
            progressStatus = "Pending";
        } else if (value.equalsIgnoreCase("Confirmed")) {
            progressStatus = "Confirmed";
        } else if (value.equalsIgnoreCase("In Progress")) {
            progressStatus = "In Progress";
        } else if (value.equalsIgnoreCase("Completed")) {
            progressStatus = "Completed";
        } else {
            throw new IllegalArgumentException(
                    "Invalid progress status.");
        }
    }

    @Override
    public void addFollowUpNote(String note) {

        if (note == null || note.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Follow-up note cannot be empty.");
        }

        followUpNote = note.trim();
    }

    @Override
    public String getFollowUpNote() {
        return followUpNote;
    }

    // Catering-specific methods

    public boolean isSuitable(int guestCount) {
        return guestCount >= minimumGuests
                && guestCount <= maximumGuests;
    }

    public boolean validateService() {
        return packageId > 0
                && packageName != null
                && !packageName.trim().isEmpty()
                && minimumGuests > 0
                && maximumGuests >= minimumGuests
                && costPerGuest >= 0;
    }

    public double calculateTotalCost(int guestCount) {

        if (!isSuitable(guestCount)) {
            throw new IllegalArgumentException(
                    "Guest count is outside the allowed range.");
        }

        return guestCount * costPerGuest;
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
