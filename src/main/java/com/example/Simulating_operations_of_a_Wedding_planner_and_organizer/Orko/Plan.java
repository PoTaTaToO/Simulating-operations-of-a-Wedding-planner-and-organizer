
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import java.io.Serializable;

public abstract class Plan implements Serializable {

    private static final long serialVersionUID = 1L;

    private int planId;
    private String weddingType;
    private String weddingDate;
    private int expectedGuests;
    private String location;
    private String preferences;

    // Constructor
    public Plan(int planId, String weddingType,
                String weddingDate, int expectedGuests,
                String location, String preferences) {

        this.planId = planId;
        this.weddingType = weddingType;
        this.weddingDate = weddingDate;
        this.expectedGuests = expectedGuests;
        this.location = location;
        this.preferences = preferences;
    }

    // Abstract method implemented by WeddingPlan
    public abstract String preparePlanDetails();

    // Validate plan information
    public boolean validatePlan() {

        return weddingType != null
                && !weddingType.trim().isEmpty()
                && weddingDate != null
                && !weddingDate.trim().isEmpty()
                && expectedGuests > 0
                && location != null
                && !location.trim().isEmpty();
    }

    // Getters and Setters

    public int getPlanId() {
        return planId;
    }

    public void setPlanId(int planId) {
        this.planId = planId;
    }

    public String getWeddingType() {
        return weddingType;
    }

    public void setWeddingType(String weddingType) {
        this.weddingType = weddingType;
    }

    public String getWeddingDate() {
        return weddingDate;
    }

    public void setWeddingDate(String weddingDate) {
        this.weddingDate = weddingDate;
    }

    public int getExpectedGuests() {
        return expectedGuests;
    }

    public void setExpectedGuests(int expectedGuests) {
        this.expectedGuests = expectedGuests;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getPreferences() {
        return preferences;
    }

    public void setPreferences(String preferences) {
        this.preferences = preferences;
    }
}
