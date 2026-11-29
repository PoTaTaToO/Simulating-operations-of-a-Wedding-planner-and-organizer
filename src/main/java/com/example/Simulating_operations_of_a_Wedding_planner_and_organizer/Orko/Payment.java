
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import java.io.Serializable;
import java.time.LocalDate;

public class Payment implements Serializable {

    private static final long serialVersionUID = 1L;

    private int paymentId;
    private int bookingId;
    private double amount;
    private String paymentDate;
    private String paymentMethod;
    private String paymentStatus;

    // Existing three-parameter constructor
    public Payment(int paymentId, int bookingId, double amount) {

        this(paymentId, bookingId, amount,
                LocalDate.now().toString(), "Cash", "Pending");
    }

    // Four-parameter constructor
    public Payment(int paymentId, int bookingId,
                   double amount, String paymentDate) {

        this(paymentId, bookingId, amount,
                paymentDate, "Cash", "Pending");
    }

    // Full constructor
    public Payment(int paymentId, int bookingId, double amount,
                   String paymentDate, String paymentMethod,
                   String paymentStatus) {

        this.paymentId = paymentId;
        this.bookingId = bookingId;
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = paymentStatus;
    }

    // Validate payment information
    public boolean validatePayment() {

        if (bookingId <= 0 || amount <= 0) {
            return false;
        }

        if (paymentDate == null || paymentDate.trim().isEmpty()
                || paymentMethod == null || paymentMethod.trim().isEmpty()
                || paymentStatus == null || paymentStatus.trim().isEmpty()) {
            return false;
        }

        try {
            LocalDate.parse(paymentDate);
            return true;

        } catch (Exception e) {
            return false;
        }
    }

    // Mark payment as paid
    public void markAsPaid() {
        paymentStatus = "Paid";
    }

    // Mark payment as pending
    public void markAsPending() {
        paymentStatus = "Pending";
    }

    // Check payment status
    public boolean isPaid() {
        return "Paid".equalsIgnoreCase(paymentStatus);
    }

    // Display payment details
    public String displayPayment() {

        return "Payment ID: " + paymentId
                + "\nBooking ID: " + bookingId
                + "\nAmount: " + amount
                + "\nPayment Date: " + paymentDate
                + "\nPayment Method: " + paymentMethod
                + "\nPayment Status: " + paymentStatus;
    }

    // Getters and setters
    public int getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(int paymentId) {
        this.paymentId = paymentId;
    }

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Payment amount must be greater than zero."
            );
        }

        this.amount = amount;
    }

    public String getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(String paymentDate) {
        this.paymentDate = paymentDate;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }
}
