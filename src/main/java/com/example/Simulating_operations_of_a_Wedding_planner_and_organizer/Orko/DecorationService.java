
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import java.io.Serializable;

public class DecorationService implements Service, Serializable {

    private static final long serialVersionUID = 1L;

    private int decorationId;
    private String decorationName;
    private String description;
    private double decorationCost;
    private boolean available;

    // Service progress information
    private String progressStatus;
    private String followUpNote;

    public DecorationService(int decorationId,
                             String decorationName,
                             String description,
                             double decorationCost,
                             boolean available) {

        this.decorationId = decorationId;
        this.decorationName = decorationName;
        this.description = description;
        this.decorationCost = decorationCost;
        this.available = available;

        this.progressStatus = "Pending";
        this.followUpNote = "";
    }

    @Override
    public String getServiceName() {
        return decorationName;
    }

    @Override
    public double getServiceCost() {
        return decorationCost;
    }

    @Override
    public String displayService() {
        return "Decoration: " + decorationName
                + "\nDescription: " + description
                + "\nCost: " + decorationCost
                + "\nAvailable: " + available
                + "\nProgress: " + progressStatus
                + "\nFollow-up Note: " + followUpNote;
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

    // Decoration-specific methods

    public boolean validateService() {
        return decorationId > 0
                && decorationName != null
                && !decorationName.trim().isEmpty()
                && decorationCost >= 0;
    }

    public boolean isAvailableForBooking() {
        return available;
    }

    // Getters and setters

    public int getDecorationId() {
        return decorationId;
    }

    public void setDecorationId(int decorationId) {
        this.decorationId = decorationId;
    }

    public String getDecorationName() {
        return decorationName;
    }

    public void setDecorationName(String decorationName) {
        this.decorationName = decorationName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getDecorationCost() {
        return decorationCost;
    }

    public void setDecorationCost(double decorationCost) {
        this.decorationCost = decorationCost;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
