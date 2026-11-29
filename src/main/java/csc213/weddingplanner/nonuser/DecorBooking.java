package csc213.weddingplanner.nonuser;

import java.io.Serializable;
import java.time.LocalDate;

public class DecorBooking implements Serializable {
    private String bookingId;
    private String eventId;
    private String clientName;
    private LocalDate eventDate;
    private String venue;
    private String themePreference;
    private double baseCost;
    private String status;
    private double customPlanCost;
    private String setupCrew;
    private String setupStage;
    private String setupPhotoPath;
    private double finalInvoiceTotal;
    private String clientReview;
    private String decoratorReply;

    public DecorBooking(String bookingId, String eventId, String clientName,
                        LocalDate eventDate, String venue, String themePreference, double baseCost) {
        this.bookingId = bookingId;
        this.eventId = eventId;
        this.clientName = clientName;
        this.eventDate = eventDate;
        this.venue = venue;
        this.themePreference = themePreference;
        this.baseCost = baseCost;
        this.status = "Pending";
        this.customPlanCost = baseCost;
        this.setupStage = "Not Started";
        this.clientReview = "5 Stars - Great stage decoration!";
    }

    public String getBookingId() { return bookingId; }
    public String getEventId() { return eventId; }
    public String getClientName() { return clientName; }
    public LocalDate getEventDate() { return eventDate; }
    public String getVenue() { return venue; }
    public String getThemePreference() { return themePreference; }
    public double getBaseCost() { return baseCost; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public double getCustomPlanCost() { return customPlanCost; }
    public void setCustomPlanCost(double customPlanCost) { this.customPlanCost = customPlanCost; }
    public String getSetupCrew() { return setupCrew; }
    public void setSetupCrew(String setupCrew) { this.setupCrew = setupCrew; }
    public String getSetupStage() { return setupStage; }
    public void setSetupStage(String setupStage) { this.setupStage = setupStage; }
    public String getSetupPhotoPath() { return setupPhotoPath; }
    public void setSetupPhotoPath(String setupPhotoPath) { this.setupPhotoPath = setupPhotoPath; }
    public double getFinalInvoiceTotal() { return finalInvoiceTotal; }
    public void setFinalInvoiceTotal(double finalInvoiceTotal) { this.finalInvoiceTotal = finalInvoiceTotal; }
    public String getClientReview() { return clientReview; }
    public String getDecoratorReply() { return decoratorReply; }
    public void setDecoratorReply(String decoratorReply) { this.decoratorReply = decoratorReply; }

    @Override
    public String toString() {
        return eventId + " - " + clientName + " (" + status + ")";
    }
}
