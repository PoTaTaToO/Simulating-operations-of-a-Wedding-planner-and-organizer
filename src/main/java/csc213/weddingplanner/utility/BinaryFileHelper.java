package csc213.weddingplanner.utility;

import csc213.weddingplanner.nonuser.*;
import csc213.weddingplanner.nonuser.*;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BinaryFileHelper {

    private static final String FILE_PATH = "wedding_planner_u5_u6.bin";

    public static class WeddingDatabase implements Serializable {
        @Serial
        private static final long serialVersionUID = 1L;

        // User-5 (Decorator) collections
        public List<DecorPackage> decorPackages = new ArrayList<>();
        public List<DecorBooking> decorBookings = new ArrayList<>();
        public List<DecorInventoryItem> decorInventory = new ArrayList<>();

        // User-6 (Photographer / Videographer) collections
        public List<MediaPackage> mediaPackages = new ArrayList<>();
        public List<ShootBooking> shootBookings = new ArrayList<>();
        public List<MediaEquipment> mediaEquipment = new ArrayList<>();
        public List<LocalDate> blockedDates = new ArrayList<>();
    }

    public static void writeToBinaryFile(WeddingDatabase db) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_PATH))) {
            oos.writeObject(db);
        }
    }

    public static WeddingDatabase readFromBinaryFile() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            WeddingDatabase seed = createSeedData();
            try {
                writeToBinaryFile(seed);
            } catch (IOException ignored) {
            }
            return seed;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (WeddingDatabase) ois.readObject();
        } catch (IOException | ClassNotFoundException ex) {
            return createSeedData();
        }
    }

    private static WeddingDatabase createSeedData() {
        WeddingDatabase db = new WeddingDatabase();

        db.decorBookings.add(new DecorBooking(
                "DB-01", "WED-101", "Nadia & Farhan",
                LocalDate.now().plusDays(20), "Radisson Ballroom", "Royal Floral", 150000.0
        ));
        db.decorInventory.add(new DecorInventoryItem("DC-01", "Stage Backdrop Frame", 10, "Good"));
        db.decorInventory.add(new DecorInventoryItem("DC-02", "Chandelier Cluster", 3, "Fair"));

        db.shootBookings.add(new ShootBooking(
                "SB-01", "WED-101", "Nadia & Farhan",
                LocalDate.now().plusDays(20), "Radisson Ballroom", 8, 95000.0
        ));
        db.mediaEquipment.add(new MediaEquipment("EQ-01", "Camera", "Canon R6 Mark II", true));
        db.mediaEquipment.add(new MediaEquipment("EQ-02", "Gimbal", "DJI RS 4", true));

        return db;
    }
}
