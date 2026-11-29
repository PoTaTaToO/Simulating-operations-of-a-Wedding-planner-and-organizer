package com.example.final_project_draft;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class VenueDataFile implements Serializable {

    private static final long serialVersionUID = 1L;

    private List<Venue> venues;
    private List<VenueBooking> bookings;

    public VenueDataFile() {
        venues = new ArrayList<>();
        bookings = new ArrayList<>();
    }

    public VenueDataFile(List<Venue> venues, List<VenueBooking> bookings) {
        this.venues = venues != null ? new ArrayList<>(venues) : new ArrayList<>();
        this.bookings = bookings != null ? new ArrayList<>(bookings) : new ArrayList<>();
    }

    public List<Venue> getVenues() {
        return venues;
    }

    public void setVenues(List<Venue> venues) {
        this.venues = venues != null ? new ArrayList<>(venues) : new ArrayList<>();
    }

    public List<VenueBooking> getBookings() {
        return bookings;
    }

    public void setBookings(List<VenueBooking> bookings) {
        this.bookings = bookings != null ? new ArrayList<>(bookings) : new ArrayList<>();
    }
}
