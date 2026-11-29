
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko.util.BinaryFileManager;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class CateringDataManager {

    private static final String CATERING_FILE =
            "data/catering_packages.dat";

    // Save all catering packages to binary file
    public static void savePackages(List<CateringPackage> packages)
            throws Exception {

        if (packages == null) {
            throw new IllegalArgumentException(
                    "Catering package list cannot be null.");
        }

        for (CateringPackage cateringPackage : packages) {

            if (cateringPackage == null
                    || !cateringPackage.validatePackage()) {

                throw new IllegalArgumentException(
                        "Invalid catering package found.");
            }
        }

        File file = new File(CATERING_FILE);
        File parent = file.getParentFile();

        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }

        BinaryFileManager.saveList(CATERING_FILE, packages);
    }

    // Load all catering packages from binary file
    public static List<CateringPackage> loadPackages() {

        try {

            File file = new File(CATERING_FILE);

            if (!file.exists()) {
                return new ArrayList<>();
            }

            List<CateringPackage> packages =
                    BinaryFileManager.loadList(CATERING_FILE);

            return packages != null
                    ? packages
                    : new ArrayList<>();

        } catch (Exception e) {

            System.err.println(
                    "Error loading catering packages: "
                            + e.getMessage());

            return new ArrayList<>();
        }
    }

    // Add a new catering package
    public static boolean addPackage(
            CateringPackage newPackage) throws Exception {

        if (newPackage == null
                || !newPackage.validatePackage()) {

            throw new IllegalArgumentException(
                    "Invalid catering package.");
        }

        List<CateringPackage> packages = loadPackages();

        for (CateringPackage existing : packages) {

            if (existing.getPackageId()
                    == newPackage.getPackageId()) {

                return false;
            }
        }

        packages.add(newPackage);
        savePackages(packages);

        return true;
    }

    // Find a package by ID
    public static CateringPackage findPackageById(int packageId) {

        for (CateringPackage cateringPackage : loadPackages()) {

            if (cateringPackage.getPackageId() == packageId) {
                return cateringPackage;
            }
        }

        return null;
    }

    // Search packages suitable for a guest count
    public static List<CateringPackage> searchPackages(int guests) {

        List<CateringPackage> matchingPackages =
                new ArrayList<>();

        if (guests <= 0) {
            return matchingPackages;
        }

        for (CateringPackage cateringPackage : loadPackages()) {

            if (cateringPackage.isGuestCountValid(guests)) {
                matchingPackages.add(cateringPackage);
            }
        }

        return matchingPackages;
    }

    // Delete a package by ID
    public static boolean deletePackage(int packageId)
            throws Exception {

        List<CateringPackage> packages = loadPackages();

        boolean removed = packages.removeIf(
                cateringPackage ->
                        cateringPackage.getPackageId() == packageId
        );

        if (removed) {
            savePackages(packages);
        }

        return removed;
    }
}
