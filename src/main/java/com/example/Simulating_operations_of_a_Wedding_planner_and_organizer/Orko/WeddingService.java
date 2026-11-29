
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import java.io.Serializable;

public class WeddingService implements Service, ServiceProvider, Serializable {

    private static final long serialVersionUID = 1L;

    private int serviceId;
    private String serviceName;
    private double serviceCost;

    private String providerName;
    private String contactNumber;
    private String serviceCategory;
    private String packageDetails;
    private String availableDate;

    private WeddingEvent assignedEvent;

    private String progressStatus;
    private String followUpNote;

    public WeddingService(int serviceId,
                          String serviceName,
                          double serviceCost,
                          String providerName,
                          String contactNumber) {

        this(serviceId, serviceName, serviceCost, providerName,
                contactNumber, "General", "Standard Package", "");
    }

    public WeddingService(int serviceId,
                          String serviceName,
                          double serviceCost,
                          String providerName,
                          String contactNumber,
                          String serviceCategory,
                          String packageDetails,
                          String availableDate) {

        this.serviceId = serviceId;
        this.serviceName = serviceName;
        this.serviceCost = serviceCost;
        this.providerName = providerName;
        this.contactNumber = contactNumber;
        this.serviceCategory = serviceCategory;
        this.packageDetails = packageDetails;
        this.availableDate = availableDate;

        this.assignedEvent = null;
        this.progressStatus = "Pending";
        this.followUpNote = "";
    }

    @Override
    public String getServiceName() {
        return serviceName;
    }

    @Override
    public double getServiceCost() {
        return serviceCost;
    }

    @Override
    public String displayService() {
        return "Service: " + serviceName
                + "\nCategory: " + serviceCategory
                + "\nCost: " + serviceCost
                + "\nProvider: " + providerName
                + "\nProgress: " + progressStatus;
    }

    @Override
    public String getProgressStatus() {
        return progressStatus;
    }

    @Override
    public void updateProgress(String status) {

        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Progress status cannot be empty."
            );
        }

        String normalizedStatus = status.trim();

        if (!normalizedStatus.equalsIgnoreCase("Pending")
                && !normalizedStatus.equalsIgnoreCase("Confirmed")
                && !normalizedStatus.equalsIgnoreCase("In Progress")
                && !normalizedStatus.equalsIgnoreCase("Completed")) {

            throw new IllegalArgumentException(
                    "Invalid status. Use Pending, Confirmed, In Progress or Completed."
            );
        }

        if (normalizedStatus.equalsIgnoreCase("Pending")) {
            progressStatus = "Pending";
        } else if (normalizedStatus.equalsIgnoreCase("Confirmed")) {
            progressStatus = "Confirmed";
        } else if (normalizedStatus.equalsIgnoreCase("In Progress")) {
            progressStatus = "In Progress";
        } else {
            progressStatus = "Completed";
        }
    }

    @Override
    public void addFollowUpNote(String note) {

        if (note == null || note.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Follow-up note cannot be empty."
            );
        }

        this.followUpNote = note.trim();
    }

    @Override
    public String getFollowUpNote() {
        return followUpNote;
    }

    @Override
    public String getProviderName() {
        return providerName;
    }

    @Override
    public String getServiceCategory() {
        return serviceCategory;
    }

    @Override
    public String getPackageDetails() {
        return packageDetails;
    }

    @Override
    public boolean isAvailable(String eventDate) {

        if (availableDate == null || availableDate.trim().isEmpty()) {
            return true;
        }

        if (eventDate == null || eventDate.trim().isEmpty()) {
            return false;
        }

        return availableDate.equals(eventDate);
    }

    @Override
    public void assignToEvent(WeddingEvent event) {

        if (event == null) {
            throw new IllegalArgumentException(
                    "Wedding event cannot be null."
            );
        }

        if (!isAvailable(event.getEventDate())) {
            throw new IllegalArgumentException(
                    "This provider is not available on the event date."
            );
        }

        if (assignedEvent != null && assignedEvent != event) {
            throw new IllegalArgumentException(
                    "This service provider is already assigned to another event."
            );
        }

        this.assignedEvent = event;
        event.addServiceProviderReference(this);

        updateProgress("Confirmed");
    }

    @Override
    public double calculateServiceCost() {
        return serviceCost;
    }

    @Override
    public void displayProviderDetails() {

        System.out.println("Provider Name: " + providerName);
        System.out.println("Contact Number: " + contactNumber);
        System.out.println("Category: " + serviceCategory);
        System.out.println("Package: " + packageDetails);
        System.out.println("Available Date: " + availableDate);
        System.out.println("Service Cost: " + serviceCost);
        System.out.println("Progress Status: " + progressStatus);
        System.out.println("Follow-up Note: " + followUpNote);
    }

    public void displayProviderInfo() {
        displayProviderDetails();
    }

    public void displayDetails() {
        System.out.println(displayService());
        displayProviderDetails();
    }

    public int getServiceId() {
        return serviceId;
    }

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public void setServiceCost(double serviceCost) {
        this.serviceCost = serviceCost;
    }

    public void setProviderName(String providerName) {
        this.providerName = providerName;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public void setServiceCategory(String serviceCategory) {
        this.serviceCategory = serviceCategory;
    }

    public void setPackageDetails(String packageDetails) {
        this.packageDetails = packageDetails;
    }

    public String getAvailableDate() {
        return availableDate;
    }

    public void setAvailableDate(String availableDate) {
        this.availableDate = availableDate;
    }

    public WeddingEvent getAssignedEvent() {
        return assignedEvent;
    }

    public void setAssignedEvent(WeddingEvent assignedEvent) {
        this.assignedEvent = assignedEvent;
    }
}
