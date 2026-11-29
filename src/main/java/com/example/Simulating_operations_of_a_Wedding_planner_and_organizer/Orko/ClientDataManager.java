
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko.util.BinaryFileManager;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class ClientDataManager {

    private static final String DATA_FOLDER = "data/";

    private static final String PLAN_FILE =
            DATA_FOLDER + "wedding_plans.dat";

    private static final String BOOKING_FILE =
            DATA_FOLDER + "client_bookings.dat";

    private static final String PAYMENT_FILE =
            DATA_FOLDER + "client_payments.dat";

    // Create data folder if it does not exist
    private static void ensureDataFolder() {

        File folder = new File(DATA_FOLDER);

        if (!folder.exists()) {
            boolean created = folder.mkdirs();

            if (!created && !folder.exists()) {
                throw new RuntimeException(
                        "Could not create data folder.");
            }
        }
    }

    // ================= WEDDING PLAN =================

    public static void saveWeddingPlan(WeddingPlan plan) {

        if (plan == null) {
            throw new IllegalArgumentException(
                    "Wedding Plan cannot be null.");
        }

        try {
            ensureDataFolder();

            BinaryFileManager.saveObject(
                    PLAN_FILE, plan);

        } catch (Exception e) {
            System.err.println(
                    "Error saving Wedding Plan: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static WeddingPlan loadWeddingPlan() {

        try {
            ensureDataFolder();

            WeddingPlan plan =
                    BinaryFileManager.loadObject(PLAN_FILE);

            return plan;

        } catch (Exception e) {
            System.err.println(
                    "Error loading Wedding Plan: " + e.getMessage());
            e.printStackTrace();

            return null;
        }
    }

    // ================= BOOKING =================

    public static void saveBookings(List<Booking> bookings) {

        if (bookings == null) {
            throw new IllegalArgumentException(
                    "Booking list cannot be null.");
        }

        try {
            ensureDataFolder();

            BinaryFileManager.saveList(
                    BOOKING_FILE, bookings);

        } catch (Exception e) {
            System.err.println(
                    "Error saving Bookings: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static List<Booking> loadBookings() {

        try {
            ensureDataFolder();

            List<Booking> bookings =
                    BinaryFileManager.loadList(BOOKING_FILE);

            if (bookings == null) {
                return new ArrayList<>();
            }

            return bookings;

        } catch (Exception e) {
            System.err.println(
                    "Error loading Bookings: " + e.getMessage());
            e.printStackTrace();

            return new ArrayList<>();
        }
    }

    // ================= PAYMENT =================

    public static void savePayments(List<Payment> payments) {

        if (payments == null) {
            throw new IllegalArgumentException(
                    "Payment list cannot be null.");
        }

        try {
            ensureDataFolder();

            BinaryFileManager.saveList(
                    PAYMENT_FILE, payments);

        } catch (Exception e) {
            System.err.println(
                    "Error saving Payments: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static List<Payment> loadPayments() {

        try {
            ensureDataFolder();

            List<Payment> payments =
                    BinaryFileManager.loadList(PAYMENT_FILE);

            if (payments == null) {
                return new ArrayList<>();
            }

            return payments;

        } catch (Exception e) {
            System.err.println(
                    "Error loading Payments: " + e.getMessage());
            e.printStackTrace();

            return new ArrayList<>();
        }
    }
}
