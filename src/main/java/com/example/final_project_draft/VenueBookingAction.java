package com.example.final_project_draft;

public class VenueBookingAction {

    private final VenueBooking booking;

    public VenueBookingAction(VenueBooking booking) {
        if (booking == null) {
            throw new IllegalArgumentException("Booking cannot be null.");
        }
        this.booking = booking;
    }

    public VenueBooking getBooking() {
        return booking;
    }

    public void confirmBooking() {
        booking.setStatus("Confirmed");
    }

    public void cancelBooking() {
        booking.setStatus("Cancelled");
    }

    public void markAsPending() {
        booking.setStatus("Pending");
    }

    public boolean isConfirmed() {
        return "Confirmed".equalsIgnoreCase(booking.getStatus());
    }

    public boolean isCancelled() {
        return "Cancelled".equalsIgnoreCase(booking.getStatus());
    }
}
