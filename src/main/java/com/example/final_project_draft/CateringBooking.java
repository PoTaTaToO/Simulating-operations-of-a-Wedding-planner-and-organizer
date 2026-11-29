
package com.example.final_project_draft;

import java.io.Serializable;

public class CateringBooking implements Serializable {

    private static final long serialVersionUID = 1L;

    private String bookingId;
    private String customerName;
    private String customerEmail;
    private String packageName;
    private String eventDate;
    private int guestCount;
    private double totalPrice;

    public CateringBooking(
            String bookingId,
            String customerName,
            String customerEmail,
            String packageName,
            String eventDate,
            int guestCount,
            double totalPrice) {

        this.bookingId = bookingId;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.packageName = packageName;
        this.eventDate = eventDate;
        this.guestCount = guestCount;
        this.totalPrice = totalPrice;
    }

    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public String getPackageName() {
        return packageName;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    public String getEventDate() {
        return eventDate;
    }

    public void setEventDate(String eventDate) {
        this.eventDate = eventDate;
    }

    public int getGuestCount() {
        return guestCount;
    }

    public void setGuestCount(int guestCount) {
        this.guestCount = guestCount;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }
}
