
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import java.util.ArrayList;
import java.util.List;

public class WeddingPlan extends Plan {

    private static final long serialVersionUID = 1L;

    private double estimatedBudget;
    private Client client;
    private Venue venue;

    private CateringPackage cateringPackage;
    private DecorationPackage decorationPackage;

    // Selected services using Service interface
    private List<Service> selectedServices;

    private String reviewStatus;
    private String reviewNote;

    public WeddingPlan(int planId, String weddingDate,
                       int expectedGuests, double estimatedBudget) {

        super(planId, "Traditional", weddingDate,
                expectedGuests, "Not specified", "");

        initializeFields(estimatedBudget);
    }

    public WeddingPlan(int planId, String weddingType,
                       String weddingDate, int expectedGuests,
                       String location, String preferences,
                       double estimatedBudget) {

        super(planId, weddingType, weddingDate,
                expectedGuests, location, preferences);

        initializeFields(estimatedBudget);
    }

    private void initializeFields(double estimatedBudget) {
        this.estimatedBudget = estimatedBudget;
        this.reviewStatus = "Pending";
        this.reviewNote = "";
        this.client = null;
        this.venue = null;
        this.cateringPackage = null;
        this.decorationPackage = null;
        this.selectedServices = new ArrayList<>();
    }

    @Override
    public String preparePlanDetails() {
        return displayPlan();
    }

    public boolean validateWeddingPlan() {
        return validatePlan() && estimatedBudget > 0;
    }

    public double calculateEstimatedCost() {
        return estimatedBudget;
    }

    // Update wedding date
    public void updatePlan(String weddingDate) {
        setWeddingDate(weddingDate);
    }

    // Update guest count
    public void updatePlan(int expectedGuests) {
        setExpectedGuests(expectedGuests);
    }

    // Update date and guest count together
    public void updatePlan(String weddingDate, int expectedGuests) {
        setWeddingDate(weddingDate);
        setExpectedGuests(expectedGuests);
    }

    // Budget methods
    public void updateBudget(double estimatedBudget) {
        if (estimatedBudget <= 0) {
            throw new IllegalArgumentException(
                    "Budget must be greater than zero."
            );
        }
        this.estimatedBudget = estimatedBudget;
    }

    public void setBudget(double amount) {
        updateBudget(amount);
    }

    public void setBudget(double amount, String note) {
        updateBudget(amount);

        if (note != null) {
            setPreferences(
                    getPreferences() + "\nBudget Note: " + note
            );
        }
    }

    // Bidirectional association with Client
    public void setClient(Client client) {
        this.client = client;

        if (client != null && client.getWeddingPlan() != this) {
            client.setWeddingPlan(this);
        }
    }

    // Unidirectional association with Venue
    public void selectVenue(Venue venue) {
        if (venue == null || !venue.validateVenue()) {
            throw new IllegalArgumentException("Invalid venue.");
        }

        if (!venue.canAccommodate(getExpectedGuests())) {
            throw new IllegalArgumentException(
                    "Venue is unavailable or has insufficient capacity."
            );
        }

        this.venue = venue;
    }

    public void removeVenue() {
        this.venue = null;
    }

    // Catering package selection
    public void selectCateringPackage(CateringPackage cateringPackage) {
        if (cateringPackage == null
                || !cateringPackage.validatePackage()
                || !cateringPackage.isGuestCountValid(getExpectedGuests())) {

            throw new IllegalArgumentException(
                    "Invalid catering package or guest count."
            );
        }

        this.cateringPackage = cateringPackage;
    }

    public void removeCateringPackage() {
        this.cateringPackage = null;
    }

    // Decoration package selection
    public void selectDecorationPackage(
            DecorationPackage decorationPackage) {

        if (decorationPackage == null
                || !decorationPackage.validatePackage()) {

            throw new IllegalArgumentException(
                    "Invalid decoration package."
            );
        }

        this.decorationPackage = decorationPackage;
    }

    public void removeDecorationPackage() {
        this.decorationPackage = null;
    }

    // Add a service using Service interface
    public void addService(Service service) {
        if (service == null
                || service.getServiceName() == null
                || service.getServiceName().trim().isEmpty()
                || service.getServiceCost() < 0) {

            throw new IllegalArgumentException(
                    "Invalid service."
            );
        }

        selectedServices.add(service);
    }

    // Remove service by object
    public boolean removeService(Service service) {
        return selectedServices.remove(service);
    }

    // Calculate all selected service costs
    public double calculateServiceTotal() {
        double total = 0;

        for (Service service : selectedServices) {
            total += service.getServiceCost();
        }

        return total;
    }

    // Calculate catering cost
    public double calculateCateringCost() {
        if (cateringPackage == null) {
            return 0;
        }

        return cateringPackage.calculateTotalCost(
                getExpectedGuests()
        );
    }

    // Calculate decoration cost
    public double calculateDecorationCost() {
        if (decorationPackage == null) {
            return 0;
        }

        return decorationPackage.calculateTotalCost();
    }

    // Calculate total selected cost
    public double calculateSelectedPackageCost() {
        return calculateCateringCost()
                + calculateDecorationCost()
                + calculateServiceTotal();
    }

    // Review client requirements
    public void reviewRequirements(String status, String note) {
        if (status == null ||
                !(status.equalsIgnoreCase("Accepted")
                        || status.equalsIgnoreCase("Rejected")
                        || status.equalsIgnoreCase("Discuss"))) {

            throw new IllegalArgumentException(
                    "Status must be Accepted, Rejected, or Discuss."
            );
        }

        this.reviewStatus = status;
        this.reviewNote = note == null ? "" : note;
    }

    // Display plan details
    public String displayPlan() {

        StringBuilder details = new StringBuilder();

        details.append("Plan ID: ").append(getPlanId())
                .append("\nWedding Type: ").append(getWeddingType())
                .append("\nWedding Date: ").append(getWeddingDate())
                .append("\nExpected Guests: ").append(getExpectedGuests())
                .append("\nLocation: ").append(getLocation())
                .append("\nPreferences: ").append(getPreferences())
                .append("\nEstimated Budget: ").append(estimatedBudget)
                .append("\nReview Status: ").append(reviewStatus)
                .append("\nReview Note: ").append(reviewNote);

        if (venue != null) {
            details.append("\n\nSelected Venue:\n")
                    .append(venue.displayVenue());
        }

        if (cateringPackage != null) {
            details.append("\n\nCatering Package:\n")
                    .append(cateringPackage.displayPackage());
        }

        if (decorationPackage != null) {
            details.append("\n\nDecoration Package:\n")
                    .append(decorationPackage.displayPackage());
        }

        details.append("\n\nSelected Services:\n");

        for (Service service : selectedServices) {
            details.append(service.displayService())
                    .append("\n--------------------\n");
        }

        details.append("\nTotal Selected Cost: ")
                .append(calculateSelectedPackageCost());

        return details.toString();
    }

    // Getters and setters
    public double getEstimatedBudget() {
        return estimatedBudget;
    }

    public void setEstimatedBudget(double estimatedBudget) {
        updateBudget(estimatedBudget);
    }

    public Client getClient() {
        return client;
    }

    public Venue getVenue() {
        return venue;
    }

    public CateringPackage getCateringPackage() {
        return cateringPackage;
    }

    public DecorationPackage getDecorationPackage() {
        return decorationPackage;
    }

    public List<Service> getSelectedServices() {
        return new ArrayList<>(selectedServices);
    }

    public String getReviewStatus() {
        return reviewStatus;
    }

    public String getReviewNote() {
        return reviewNote;
    }

    public void setReviewStatus(String reviewStatus) {
        this.reviewStatus = reviewStatus;
    }

    public void setReviewNote(String reviewNote) {
        this.reviewNote = reviewNote;
    }
}
