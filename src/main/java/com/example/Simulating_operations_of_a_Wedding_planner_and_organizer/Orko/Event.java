
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import java.io.Serializable;
import java.time.LocalDate;

public abstract class Event implements Serializable {

    private static final long serialVersionUID = 1L;

    private int eventId;
    private String eventName;
    private String eventDate;
    private String location;
    private String coupleName;
    private int guestCount;

    // Existing four-parameter constructor
    public Event(int eventId, String eventName,
                 String eventDate, String location) {

        this(eventId, eventName, eventDate, location, 0);
    }

    // Five-parameter constructor
    public Event(int eventId, String eventName,
                 String eventDate, String location,
                 int guestCount) {

        this.eventId = eventId;
        this.eventName = eventName;
        this.eventDate = eventDate;
        this.location = location;
        this.guestCount = guestCount;
        this.coupleName = "";
    }

    // Abstract methods
    public abstract String getEventType();

    public abstract boolean collectAndValidateDetails();

    // Validate common event details
    public boolean validateEventDetails() {

        if (eventId <= 0
                || eventName == null
                || eventName.trim().isEmpty()
                || eventDate == null
                || eventDate.trim().isEmpty()
                || location == null
                || location.trim().isEmpty()
                || guestCount < 0) {

            return false;
        }

        try {
            LocalDate date = LocalDate.parse(eventDate);
            return !date.isBefore(LocalDate.now());

        } catch (Exception e) {
            return false;
        }
    }

    // Display event information
    public String displayDetails() {

        return "Event ID: " + eventId
                + "\nEvent Name: " + eventName
                + "\nEvent Date: " + eventDate
                + "\nLocation: " + location
                + "\nCouple Name: " + coupleName
                + "\nGuest Count: " + guestCount;
    }

    // Getters and setters
    public int getEventId() {
        return eventId;
    }

    public void setEventId(int eventId) {
        this.eventId = eventId;
    }

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public String getEventDate() {
        return eventDate;
    }

    public void setEventDate(String eventDate) {
        this.eventDate = eventDate;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getCoupleName() {
        return coupleName;
    }

    public void setCoupleName(String coupleName) {
        this.coupleName = coupleName;
    }

    public int getGuestCount() {
        return guestCount;
    }

    public void setGuestCount(int guestCount) {
        this.guestCount = guestCount;
    }
}
