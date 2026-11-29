package com.example.final_project_draft;

import java.io.Serializable;

public class VenueRequirement implements Serializable {

    private static final long serialVersionUID = 1L;

    private int requirementId;
    private int venueId;
    private String requirementName;
    private String description;
    private boolean mandatory;

    public VenueRequirement() {
    }

    public VenueRequirement(int requirementId, int venueId,
                            String requirementName,
                            String description, boolean mandatory) {
        this.requirementId = requirementId;
        this.venueId = venueId;
        this.requirementName = requirementName;
        this.description = description;
        this.mandatory = mandatory;
    }

    public int getRequirementId() {
        return requirementId;
    }

    public void setRequirementId(int requirementId) {
        this.requirementId = requirementId;
    }

    public int getVenueId() {
        return venueId;
    }

    public void setVenueId(int venueId) {
        this.venueId = venueId;
    }

    public String getRequirementName() {
        return requirementName;
    }

    public void setRequirementName(String requirementName) {
        this.requirementName = requirementName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isMandatory() {
        return mandatory;
    }

    public void setMandatory(boolean mandatory) {
        this.mandatory = mandatory;
    }
}
