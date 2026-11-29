
package com.example.final_project_draft;

import java.io.Serializable;

public class Venue implements Serializable {

    private static final long serialVersionUID = 1L;

    private String venueId;
    private String venueName;
    private String location;
    private int capacity;
    private double price;
    private boolean available;

    public Venue() {
    }

    public Venue(
            String venueId,
            String venueName,
            String location,
            int capacity,
            double price,
            boolean available) {

        this.venueId = venueId;
        this.venueName = venueName;
        this.location = location;
        this.capacity = capacity;
        this.price = price;
        this.available = available;
    }

    public String getVenueId() {
        return venueId;
    }

    public void setVenueId(String venueId) {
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

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
