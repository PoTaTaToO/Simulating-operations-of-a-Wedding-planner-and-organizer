package com.example.final_project_draft;

import java.io.Serializable;

public class VenueBooking implements Serializable {

    private static final long serialVersionUID = 1L;

    private int bookingId;
    private int venueId;
    private String customerName;
    private String eventDate;
    private String eventType;
    private int guestCount;
    private String status;

    public VenueBooking() {
    }

    public VenueBooking(int bookingId, int venueId, String customerName,
                        String eventDate, String eventType,
                        int guestCount, String status) {
        this.bookingId = bookingId;
        this.venueId = venueId;
        this.customerName = customerName;
        this.eventDate = eventDate;
        this.eventType = eventType;
        this.guestCount = guestCount;
        this.status = status;
    }

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public int getVenueId() {
        return venueId;
    }

    public void setVenueId(int venueId) {
        this.venueId = venueId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getEventDate() {
        return eventDate;
    }

    public void setEventDate(String eventDate) {
        this.eventDate = eventDate;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public int getGuestCount() {
        return guestCount;
    }

    public void setGuestCount(int guestCount) {
        this.guestCount = guestCount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
