
package com.example.final_project_draft;

import java.io.Serializable;

public class OutdoorVenue extends Venue implements Serializable {

    private static final long serialVersionUID = 1L;

    private boolean hasGarden;
    private boolean hasParking;
    private String outdoorType;

    public OutdoorVenue() {
        super();
    }

    public OutdoorVenue(String venueId,
                        String venueName,
                        String location,
                        int capacity,
                        double price,
                        boolean available,
                        boolean hasGarden,
                        boolean hasParking,
                        String outdoorType) {

        super(venueId, venueName, location, capacity, price, available);

        this.hasGarden = hasGarden;
        this.hasParking = hasParking;
        this.outdoorType = outdoorType;
    }

    public boolean isHasGarden() {
        return hasGarden;
    }

    public void setHasGarden(boolean hasGarden) {
        this.hasGarden = hasGarden;
    }

    public boolean isHasParking() {
        return hasParking;
    }

    public void setHasParking(boolean hasParking) {
        this.hasParking = hasParking;
    }

    public String getOutdoorType() {
        return outdoorType;
    }

    public void setOutdoorType(String outdoorType) {
        this.outdoorType = outdoorType;
    }
}
