
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko.util.BinaryFileManager;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class DecorationDataManager {

    private static final String DECORATION_FILE =
            "data/decoration_packages.dat";

    public static void savePackages(
            List<DecorationPackage> packages) throws Exception {

        if (packages == null) {
            throw new IllegalArgumentException(
                    "Decoration package list cannot be null.");
        }

        for (DecorationPackage decorationPackage : packages) {
            if (decorationPackage == null
                    || !decorationPackage.validatePackage()) {
                throw new IllegalArgumentException(
                        "Invalid decoration package found.");
            }
        }

        File file = new File(DECORATION_FILE);
        File parent = file.getParentFile();

        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }

        BinaryFileManager.saveList(DECORATION_FILE, packages);
    }

    public static List<DecorationPackage> loadPackages() {

        try {
            File file = new File(DECORATION_FILE);

            if (!file.exists()) {
                return new ArrayList<>();
            }

            List<DecorationPackage> packages =
                    BinaryFileManager.loadList(DECORATION_FILE);

            return packages == null
                    ? new ArrayList<>()
                    : packages;

        } catch (Exception e) {
            System.err.println(
                    "Could not load decoration packages: "
                            + e.getMessage());
            return new ArrayList<>();
        }
    }

    public static boolean addPackage(
            DecorationPackage newPackage) throws Exception {

        if (newPackage == null || !newPackage.validatePackage()) {
            throw new IllegalArgumentException(
                    "Invalid decoration package.");
        }

        List<DecorationPackage> packages = loadPackages();

        for (DecorationPackage existing : packages) {
            if (existing.getPackageId() == newPackage.getPackageId()) {
                return false;
            }
        }

        packages.add(newPackage);
        savePackages(packages);

        return true;
    }

    public static DecorationPackage findPackageById(int packageId) {

        for (DecorationPackage decorationPackage : loadPackages()) {
            if (decorationPackage.getPackageId() == packageId) {
                return decorationPackage;
            }
        }

        return null;
    }

    public static boolean deletePackage(int packageId)
            throws Exception {

        List<DecorationPackage> packages = loadPackages();

        boolean removed = packages.removeIf(
                decorationPackage ->
                        decorationPackage.getPackageId() == packageId
        );

        if (removed) {
            savePackages(packages);
        }

        return removed;
    }
}
