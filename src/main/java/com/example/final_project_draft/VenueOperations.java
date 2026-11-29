
package com.example.final_project_draft;

import java.util.ArrayList;
import java.util.List;

public class VenueOperations {

    private final List<Venue> venues = new ArrayList<>();

    public void addVenue(Venue venue) {
        if (venue != null) {
            Venue existingVenue = searchVenue(venue.getVenueId());

            if (existingVenue == null) {
                venues.add(venue);
            }
        }
    }

    public boolean deleteVenue(String venueId) {
        if (venueId == null || venueId.trim().isEmpty()) {
            return false;
        }

        return venues.removeIf(
                venue -> venue.getVenueId().equalsIgnoreCase(venueId.trim())
        );
    }

    public Venue searchVenue(String venueId) {
        if (venueId == null || venueId.trim().isEmpty()) {
            return null;
        }

        for (Venue venue : venues) {
            if (venue.getVenueId().equalsIgnoreCase(venueId.trim())) {
                return venue;
            }
        }

        return null;
    }

    public boolean updateVenue(Venue updatedVenue) {
        if (updatedVenue == null) {
            return false;
        }

        for (int i = 0; i < venues.size(); i++) {
            if (venues.get(i).getVenueId()
                    .equalsIgnoreCase(updatedVenue.getVenueId())) {

                venues.set(i, updatedVenue);
                return true;
            }
        }

        return false;
    }

    public List<Venue> getAllVenues() {
        return new ArrayList<>(venues);
    }

    public void clearAllVenues() {
        venues.clear();
    }
}
