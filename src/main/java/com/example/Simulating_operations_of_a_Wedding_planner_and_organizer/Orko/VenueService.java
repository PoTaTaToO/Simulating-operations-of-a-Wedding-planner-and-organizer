
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import java.io.Serializable;

public class VenueService implements Serializable {

    private static final long serialVersionUID = 1L;

    private int venueId;
    private String venueName;
    private String location;
    private double rentalCost;
    private int capacity;
    private String availableDate;

    public VenueService(int venueId,
                        String venueName,
                        String location,
                        double rentalCost,
                        int capacity,
                        String availableDate) {

        this.venueId = venueId;
        this.venueName = venueName;
        this.location = location;
        this.rentalCost = rentalCost;
        this.capacity = capacity;
        this.availableDate = availableDate;
    }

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

    public double getRentalCost() {
        return rentalCost;
    }

    public void setRentalCost(double rentalCost) {
        this.rentalCost = rentalCost;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getAvailableDate() {
        return availableDate;
    }

    public void setAvailableDate(String availableDate) {
        this.availableDate = availableDate;
    }

    public boolean isAvailable(int expectedGuests) {
        return expectedGuests > 0 && expectedGuests <= capacity;
    }

    public void displayDetails() {
        System.out.println("Venue ID: " + venueId);
        System.out.println("Venue Name: " + venueName);
        System.out.println("Location: " + location);
        System.out.println("Rental Cost: " + rentalCost);
        System.out.println("Capacity: " + capacity);
        System.out.println("Available Date: " + availableDate);
    }
}
