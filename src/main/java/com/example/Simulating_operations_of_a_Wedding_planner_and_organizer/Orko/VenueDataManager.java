
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko.util.BinaryFileManager;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class VenueDataManager {

    private static final String VENUE_FILE = "data/venues.dat";

    // Load saved venues and add any missing predefined venues.
    public static List<Venue> loadVenues() {

        ensureDataFolder();

        List<Venue> venues = new ArrayList<>();

        try {
            Object data = BinaryFileManager.loadObject(VENUE_FILE);

            if (data instanceof List<?>) {
                for (Object item : (List<?>) data) {
                    if (item instanceof Venue) {
                        venues.add((Venue) item);
                    }
                }
            }

        } catch (Exception e) {
            System.err.println("Could not load venues: " + e.getMessage());
            e.printStackTrace();
        }

        // Add predefined venues that are missing from the saved file.
        boolean changed = addMissingDefaultVenues(venues);

        // Save if the file was missing, invalid, empty, or updated.
        if (changed || !new File(VENUE_FILE).exists()) {
            saveVenues(venues);
        }

        return new ArrayList<>(venues);
    }

    // Add predefined venues without deleting existing venues.
    private static boolean addMissingDefaultVenues(List<Venue> venues) {

        boolean changed = false;

        for (Venue defaultVenue : createDefaultVenues()) {

            boolean alreadyExists = false;

            for (Venue existing : venues) {
                if (existing.getVenueId() == defaultVenue.getVenueId()) {
                    alreadyExists = true;
                    break;
                }
            }

            if (!alreadyExists) {
                venues.add(defaultVenue);
                changed = true;
            }
        }

        return changed;
    }

    // Save venue list to binary file.
    public static boolean saveVenues(List<Venue> venues) {

        ensureDataFolder();

        try {
            BinaryFileManager.saveObject(
                    VENUE_FILE,
                    new ArrayList<>(venues)
            );

            return true;

        } catch (Exception e) {
            System.err.println("Could not save venues: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Ten predefined sample wedding venues in Dhaka.
    private static List<Venue> createDefaultVenues() {

        List<Venue> venues = new ArrayList<>();

        venues.add(new Venue(1, "Gulshan Grand Convention Hall",
                "Gulshan", 1200, 250000, true));

        venues.add(new Venue(2, "Banani Celebration Centre",
                "Banani", 800, 180000, true));

        venues.add(new Venue(3, "Dhanmondi Royal Community Center",
                "Dhanmondi", 600, 140000, true));

        venues.add(new Venue(4, "Uttara Palace Convention Hall",
                "Uttara", 1000, 200000, true));

        venues.add(new Venue(5, "Bashundhara Grand Ballroom",
                "Bashundhara", 1500, 300000, true));

        venues.add(new Venue(6, "Mirpur Wedding Convention Center",
                "Mirpur", 700, 120000, true));

        venues.add(new Venue(7, "Mohammadpur Royal Community Hall",
                "Mohammadpur", 500, 100000, true));

        venues.add(new Venue(8, "Tejgaon Grand Event Center",
                "Tejgaon", 1000, 220000, true));

        venues.add(new Venue(9, "Motijheel Celebration Hall",
                "Motijheel", 650, 130000, true));

        venues.add(new Venue(10, "Baily Road Wedding Palace",
                "Baily Road", 750, 170000, true));

        return venues;
    }

    // Add a new venue.
    public static boolean addVenue(Venue venue) {

        if (venue == null || !venue.validateVenue()) {
            return false;
        }

        List<Venue> venues = loadVenues();

        for (Venue existing : venues) {
            if (existing.getVenueId() == venue.getVenueId()) {
                return false;
            }
        }

        venues.add(venue);

        return saveVenues(venues);
    }

    // Find venue by ID.
    public static Venue findVenueById(int venueId) {

        for (Venue venue : loadVenues()) {
            if (venue.getVenueId() == venueId) {
                return venue;
            }
        }

        return null;
    }

    // Search available venues by location and guest capacity.
    public static List<Venue> searchVenues(
            String location,
            int expectedGuests) {

        List<Venue> results = new ArrayList<>();

        if (expectedGuests <= 0) {
            return results;
        }

        String searchLocation =
                location == null ? "" : location.trim().toLowerCase();

        for (Venue venue : loadVenues()) {

            boolean locationMatches =
                    searchLocation.isEmpty()
                            || venue.getLocation().toLowerCase()
                            .contains(searchLocation);

            boolean capacityMatches =
                    venue.getCapacity() >= expectedGuests;

            if (locationMatches
                    && capacityMatches
                    && venue.isAvailable()) {

                results.add(venue);
            }
        }

        return results;
    }

    // Delete venue by ID.
    public static boolean deleteVenue(int venueId) {

        List<Venue> venues = loadVenues();

        boolean removed = venues.removeIf(
                venue -> venue.getVenueId() == venueId
        );

        if (!removed) {
            return false;
        }

        return saveVenues(venues);
    }

    // Ensure data directory exists.
    private static void ensureDataFolder() {

        File folder = new File("data");

        if (!folder.exists() && !folder.mkdirs()) {
            System.err.println("Could not create data directory.");
        }
    }
}
