
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import java.io.Serializable;
import java.time.LocalDate;

public class Booking implements Serializable {

    private static final long serialVersionUID = 1L;

    private int bookingId;
    private int clientId;
    private int planId;
    private String serviceName;
    private String bookingDate;
    private double amount;
    private String bookingStatus;

    // Existing four-parameter constructor
    public Booking(int bookingId, int clientId,
                   String serviceName, double amount) {

        this(bookingId, clientId, 0, serviceName,
                LocalDate.now().toString(), amount, "Pending");
    }

    // Five-parameter constructor
    public Booking(int bookingId, int clientId,
                   String serviceName, String bookingDate,
                   double amount) {

        this(bookingId, clientId, 0, serviceName,
                bookingDate, amount, "Pending");
    }

    // Full constructor
    public Booking(int bookingId, int clientId, int planId,
                   String serviceName, String bookingDate,
                   double amount, String bookingStatus) {

        this.bookingId = bookingId;
        this.clientId = clientId;
        this.planId = planId;
        this.serviceName = serviceName;
        this.bookingDate = bookingDate;
        this.amount = amount;
        this.bookingStatus = bookingStatus;
    }

    // Validate booking information
    public boolean validateBooking() {

        if (bookingId <= 0 || clientId <= 0 || amount <= 0) {
            return false;
        }

        if (serviceName == null || serviceName.trim().isEmpty()
                || bookingDate == null || bookingDate.trim().isEmpty()
                || bookingStatus == null || bookingStatus.trim().isEmpty()) {
            return false;
        }

        try {
            LocalDate.parse(bookingDate);
            return true;

        } catch (Exception e) {
            return false;
        }
    }

    // Confirm booking
    public void confirmBooking() {
        bookingStatus = "Confirmed";
    }

    // Cancel booking
    public void cancelBooking() {
        bookingStatus = "Cancelled";
    }

    // Check confirmation
    public boolean isConfirmed() {
        return "Confirmed".equalsIgnoreCase(bookingStatus);
    }

    // Display booking information
    public String displayBooking() {

        return "Booking ID: " + bookingId
                + "\nClient ID: " + clientId
                + "\nPlan ID: " + planId
                + "\nService: " + serviceName
                + "\nBooking Date: " + bookingDate
                + "\nAmount: " + amount
                + "\nStatus: " + bookingStatus;
    }

    // Getters and setters
    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public int getClientId() {
        return clientId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public int getPlanId() {
        return planId;
    }

    public void setPlanId(int planId) {
        this.planId = planId;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(String bookingDate) {
        this.bookingDate = bookingDate;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Booking amount must be greater than zero."
            );
        }

        this.amount = amount;
    }

    public String getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(String bookingStatus) {
        this.bookingStatus = bookingStatus;
    }
}
