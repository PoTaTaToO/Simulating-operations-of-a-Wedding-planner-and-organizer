
package com.example.final_project_draft;

import java.util.ArrayList;
import java.util.List;

public class VenueManager {

    private final List<Venue> venues = new ArrayList<>();

    public void addVenue(Venue venue) {
        if (venue != null && getVenue(venue.getVenueId()) == null) {
            venues.add(venue);
        }
    }

    public boolean removeVenue(String venueId) {
        if (venueId == null || venueId.trim().isEmpty()) {
            return false;
        }

        return venues.removeIf(
                venue -> venue.getVenueId().equalsIgnoreCase(venueId.trim())
        );
    }

    public Venue getVenue(String venueId) {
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

    public List<Venue> getAllVenues() {
        return new ArrayList<>(venues);
    }

    public boolean updateVenue(Venue updatedVenue) {
        if (updatedVenue == null || updatedVenue.getVenueId() == null) {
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

    public void clearVenues() {
        venues.clear();
    }
}
