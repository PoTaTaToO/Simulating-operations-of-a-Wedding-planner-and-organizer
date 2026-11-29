
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BookingPaymentController {

    @FXML
    private Label venueCostLabel;

    @FXML
    private Label cateringCostLabel;

    @FXML
    private Label decorationCostLabel;

    @FXML
    private Label otherServicesCostLabel;

    @FXML
    private Label totalAmountLabel;

    @FXML
    private Button markPaidButton;

    private WeddingPlan currentPlan;

    private double venueCost;
    private double cateringCost;
    private double decorationCost;
    private double otherServicesCost;
    private double totalAmount;

    // Receive Wedding Plan from Client Dashboard
    public boolean setWeddingPlan(WeddingPlan plan) {

        currentPlan = plan;

        if (currentPlan == null) {
            showAlert(
                    Alert.AlertType.WARNING,
                    "No Wedding Plan",
                    "No Wedding Plan was received."
            );
            return false;
        }

        if (currentPlan.getClient() == null) {
            showAlert(
                    Alert.AlertType.WARNING,
                    "Client Information Missing",
                    "Client information is missing."
            );
            return false;
        }

        if (currentPlan.getVenue() == null
                || currentPlan.getCateringPackage() == null
                || currentPlan.getDecorationPackage() == null) {

            showAlert(
                    Alert.AlertType.WARNING,
                    "Incomplete Selection",
                    "Please select Venue, Catering and Decoration first."
            );

            return false;
        }

        calculateCosts();
        displayCosts();

        return true;
    }

    // Calculate all selected package costs
    private void calculateCosts() {

        venueCost = currentPlan.getVenue().getRentalCost();

        cateringCost = currentPlan.calculateCateringCost();

        decorationCost = currentPlan.calculateDecorationCost();

        otherServicesCost = currentPlan.calculateServiceTotal();

        totalAmount = venueCost
                + cateringCost
                + decorationCost
                + otherServicesCost;
    }

    // Display cost details
    private void displayCosts() {

        venueCostLabel.setText(formatMoney(venueCost));

        cateringCostLabel.setText(formatMoney(cateringCost));

        decorationCostLabel.setText(formatMoney(decorationCost));

        otherServicesCostLabel.setText(formatMoney(otherServicesCost));

        totalAmountLabel.setText(formatMoney(totalAmount));
    }

    private String formatMoney(double amount) {

        return String.format("৳ %,.2f", amount);
    }

    // Payment Done button
    @FXML
    public void handleMarkAsPaid() {

        if (currentPlan == null) {
            showAlert(
                    Alert.AlertType.ERROR,
                    "Booking Error",
                    "Wedding Plan information is missing."
            );
            return;
        }

        if (totalAmount <= 0
                || Double.isNaN(totalAmount)
                || Double.isInfinite(totalAmount)) {

            showAlert(
                    Alert.AlertType.ERROR,
                    "Invalid Amount",
                    "Your total booking amount is invalid."
            );
            return;
        }

        boolean saved = saveBookingAndPayment();

        if (!saved) {
            showAlert(
                    Alert.AlertType.ERROR,
                    "Booking Error",
                    "Your booking could not be saved. Please try again."
            );
            return;
        }

        String confirmationNumber =
                "WP-" + currentPlan.getPlanId();

        Alert confirmation = new Alert(
                Alert.AlertType.INFORMATION
        );

        confirmation.setTitle("Booking Confirmation");

        confirmation.setHeaderText(
                "Payment Completed Successfully!"
        );

        confirmation.setContentText(
                "Congratulations!\n\n"
                        + "Your wedding booking has been confirmed.\n\n"
                        + "Confirmation Number: " + confirmationNumber + "\n"
                        + "Total Amount: " + formatMoney(totalAmount) + "\n"
                        + "Payment Method: bKash\n"
                        + "Payment Status: Paid\n\n"
                        + "For any further queries, please contact:\n"
                        + "018XXXXXXXX\n\n"
                        + "Thank you for choosing our Wedding Planner!"
        );

        confirmation.showAndWait();
    }

    // Save confirmed Booking and Paid Payment
    private boolean saveBookingAndPayment() {

        try {

            List<Booking> bookings =
                    ClientDataManager.loadBookings();

            List<Payment> payments =
                    ClientDataManager.loadPayments();

            if (bookings == null) {
                bookings = new ArrayList<>();
            }

            if (payments == null) {
                payments = new ArrayList<>();
            }

            Booking existingBooking = null;

            for (Booking booking : bookings) {

                if (booking != null
                        && booking.getPlanId() == currentPlan.getPlanId()) {

                    existingBooking = booking;
                    break;
                }
            }

            if (existingBooking == null) {

                int bookingId = getNextBookingId(bookings);

                String bookingDate = currentPlan.getWeddingDate();

                if (bookingDate == null || bookingDate.isBlank()) {
                    bookingDate = LocalDate.now().toString();
                }

                Booking newBooking = new Booking(
                        bookingId,
                        currentPlan.getClient().getClientId(),
                        currentPlan.getPlanId(),
                        "Venue, Catering, Decoration and Other Services",
                        bookingDate,
                        totalAmount,
                        "Confirmed"
                );

                if (!newBooking.validateBooking()) {
                    return false;
                }

                bookings.add(newBooking);

                existingBooking = newBooking;

            } else {

                existingBooking.setAmount(totalAmount);
                existingBooking.confirmBooking();
            }

            ClientDataManager.saveBookings(bookings);

            // Verify that the booking was saved
            List<Booking> verifiedBookings =
                    ClientDataManager.loadBookings();

            boolean bookingFound = false;

            for (Booking booking : verifiedBookings) {

                if (booking != null
                        && booking.getBookingId()
                        == existingBooking.getBookingId()) {

                    bookingFound = true;
                    break;
                }
            }

            if (!bookingFound) {
                return false;
            }

            // Find existing payment
            Payment existingPayment = null;

            for (Payment payment : payments) {

                if (payment != null
                        && payment.getBookingId()
                        == existingBooking.getBookingId()) {

                    existingPayment = payment;
                    break;
                }
            }

            if (existingPayment == null) {

                int paymentId = getNextPaymentId(payments);

                Payment newPayment = new Payment(
                        paymentId,
                        existingBooking.getBookingId(),
                        totalAmount,
                        LocalDate.now().toString(),
                        "bKash",
                        "Paid"
                );

                if (!newPayment.validatePayment()) {
                    return false;
                }

                payments.add(newPayment);

            } else {

                existingPayment.setAmount(totalAmount);
                existingPayment.markAsPaid();
            }

            ClientDataManager.savePayments(payments);

            // Verify that the payment was saved
            List<Payment> verifiedPayments =
                    ClientDataManager.loadPayments();

            for (Payment payment : verifiedPayments) {

                if (payment != null
                        && payment.getBookingId()
                        == existingBooking.getBookingId()
                        && payment.isPaid()) {

                    return true;
                }
            }

            return false;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    private int getNextBookingId(List<Booking> bookings) {

        int maxId = 0;

        for (Booking booking : bookings) {

            if (booking != null
                    && booking.getBookingId() > maxId) {

                maxId = booking.getBookingId();
            }
        }

        return maxId + 1;
    }

    private int getNextPaymentId(List<Payment> payments) {

        int maxId = 0;

        for (Payment payment : payments) {

            if (payment != null
                    && payment.getPaymentId() > maxId) {

                maxId = payment.getPaymentId();
            }
        }

        return maxId + 1;
    }

    private void showAlert(
            Alert.AlertType type,
            String title,
            String message
    ) {

        Alert alert = new Alert(type);

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }
}
