package csc213.weddingplanner.nonuser;

import java.io.Serializable;
import java.time.LocalDate;

public class ShootBooking implements Serializable {
    private String bookingId;
    private String eventId;
    private String clientName;
    private LocalDate shootDate;
    private String venue;
    private int hours;
    private double packageFee;
    private String status;
    private String crewAndGear;
    private String previewLink;
    private String galleryPin;
    private String editingStage;
    private int progressPercent;
    private double totalExpenses;
    private double netProfit;
    private boolean reviewRequested;

    public ShootBooking(String bookingId, String eventId, String clientName,
                        LocalDate shootDate, String venue, int hours, double packageFee) {
        this.bookingId = bookingId;
        this.eventId = eventId;
        this.clientName = clientName;
        this.shootDate = shootDate;
        this.venue = venue;
        this.hours = hours;
        this.packageFee = packageFee;
        this.status = "Pending";
        this.editingStage = "Backup";
        this.progressPercent = 20;
    }

    public String getBookingId() { return bookingId; }
    public String getEventId() { return eventId; }
    public String getClientName() { return clientName; }
    public LocalDate getShootDate() { return shootDate; }
    public String getVenue() { return venue; }
    public int getHours() { return hours; }
    public double getPackageFee() { return packageFee; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getCrewAndGear() { return crewAndGear; }
    public void setCrewAndGear(String crewAndGear) { this.crewAndGear = crewAndGear; }
    public String getPreviewLink() { return previewLink; }
    public void setPreviewLink(String previewLink) { this.previewLink = previewLink; }
    public String getGalleryPin() { return galleryPin; }
    public void setGalleryPin(String galleryPin) { this.galleryPin = galleryPin; }
    public String getEditingStage() { return editingStage; }
    public void setEditingStage(String editingStage) { this.editingStage = editingStage; }
    public int getProgressPercent() { return progressPercent; }
    public void setProgressPercent(int progressPercent) { this.progressPercent = progressPercent; }
    public double getTotalExpenses() { return totalExpenses; }
    public void setTotalExpenses(double totalExpenses) { this.totalExpenses = totalExpenses; }
    public double getNetProfit() { return netProfit; }
    public void setNetProfit(double netProfit) { this.netProfit = netProfit; }
    public boolean isReviewRequested() { return reviewRequested; }
    public void setReviewRequested(boolean reviewRequested) { this.reviewRequested = reviewRequested; }

    @Override
    public String toString() {
        return eventId + " - " + clientName + " (" + status + ")";
    }
}
