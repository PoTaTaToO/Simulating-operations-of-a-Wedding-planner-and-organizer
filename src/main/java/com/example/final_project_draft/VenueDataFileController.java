
package com.example.final_project_draft;

import com.example.final_project_draft.Util.BinaryFileManager;

import java.util.ArrayList;

public class VenueDataFileController {

    private static final String FILE_NAME = "venue_data.dat";

    public VenueDataFileController() {
        // No object creation required for BinaryFileManager.
    }

    public void saveVenueData(VenueDataFile venueData) {
        if (venueData == null) {
            throw new IllegalArgumentException(
                    "Venue data cannot be null."
            );
        }

        BinaryFileManager.saveData(FILE_NAME, venueData);
    }

    public VenueDataFile loadVenueData() {

        Object data = BinaryFileManager.loadData(FILE_NAME);

        if (data instanceof VenueDataFile) {
            return (VenueDataFile) data;
        }

        return new VenueDataFile(
                new ArrayList<>(),
                new ArrayList<>()
        );
    }

    public boolean deleteVenueData() {
        return BinaryFileManager.deleteFile(FILE_NAME);
    }

    public boolean venueDataExists() {
        return BinaryFileManager.fileExists(FILE_NAME);
    }
}
