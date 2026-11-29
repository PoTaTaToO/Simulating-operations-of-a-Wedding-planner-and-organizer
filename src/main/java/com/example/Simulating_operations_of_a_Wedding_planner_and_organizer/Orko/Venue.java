
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import java.io.Serializable;

public class Venue implements Serializable {

    private static final long serialVersionUID = 1L;

    private int venueId;
    private String venueName;
    private String location;
    private int capacity;
    private double rentalCost;
    private boolean available;

    public Venue(int venueId, String venueName,
                 String location, int capacity,
                 double rentalCost, boolean available) {

        this.venueId = venueId;
        this.venueName = venueName;
        this.location = location;
        this.capacity = capacity;
        this.rentalCost = rentalCost;
        this.available = available;
    }

    // Check whether venue can accommodate the guests
    public boolean canAccommodate(int guestCount) {
        return available
                && guestCount > 0
                && capacity >= guestCount;
    }

    // Validate venue information
    public boolean validateVenue() {
        return venueId > 0
                && venueName != null
                && !venueName.trim().isEmpty()
                && location != null
                && !location.trim().isEmpty()
                && capacity > 0
                && rentalCost >= 0;
    }

    // Display venue information
    public String displayVenue() {
        return "Venue ID: " + venueId
                + "\nVenue Name: " + venueName
                + "\nLocation: " + location
                + "\nCapacity: " + capacity
                + "\nRental Cost: " + rentalCost
                + "\nAvailable: " + available;
    }

    // Getters and setters
    public int getVenueId() {
        return venueId;
    }

    public void setVenueId(int venueId) {
        this.venueId = venueId;
    }

    public String getVenueName() {
        return venueName;
    }

    public void setVenueName(String venueName) {
        this.venueName = venueName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public double getRentalCost() {
        return rentalCost;
    }

    public void setRentalCost(double rentalCost) {
        if (rentalCost < 0) {
            throw new IllegalArgumentException(
                    "Rental cost cannot be negative."
            );
        }
        this.rentalCost = rentalCost;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
