package com.example.final_project_draft;

import java.io.Serializable;

public class VenueFacility implements Serializable {

    private static final long serialVersionUID = 1L;

    private int facilityId;
    private String facilityName;
    private String description;
    private double additionalCost;
    private boolean available;

    public VenueFacility() {
    }

    public VenueFacility(int facilityId, String facilityName,
                         String description, double additionalCost,
                         boolean available) {
        this.facilityId = facilityId;
        this.facilityName = facilityName;
        this.description = description;
        this.additionalCost = additionalCost;
        this.available = available;
    }

    public int getFacilityId() {
        return facilityId;
    }

    public void setFacilityId(int facilityId) {
        this.facilityId = facilityId;
    }

    public String getFacilityName() {
        return facilityName;
    }

    public void setFacilityName(String facilityName) {
        this.facilityName = facilityName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getAdditionalCost() {
        return additionalCost;
    }

    public void setAdditionalCost(double additionalCost) {
        this.additionalCost = additionalCost;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
