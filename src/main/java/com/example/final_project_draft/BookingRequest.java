

package com.example.final_project_draft;

import java.io.Serializable;

public class BookingRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    private String customerName;
    private String customerEmail;
    private String phoneNumber;
    private String eventDate;
    private String eventType;
    private String venueName;
    private String cateringPackage;
    private int guestCount;
    private String status;

    public BookingRequest() {
        this.status = "Pending";
    }

    public BookingRequest(String customerName, String customerEmail,
                          String phoneNumber, String eventDate,
                          String eventType, String venueName,
                          String cateringPackage, int guestCount) {

        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.phoneNumber = phoneNumber;
        this.eventDate = eventDate;
        this.eventType = eventType;
        this.venueName = venueName;
        this.cateringPackage = cateringPackage;
        this.guestCount = guestCount;
        this.status = "Pending";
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

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEventDate() {
        return eventDate;
    }

    public void setEventDate(String eventDate) {
        this.eventDate = eventDate;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public String getVenueName() {
        return venueName;
    }

    public void setVenueName(String venueName) {
        this.venueName = venueName;
    }

    public String getCateringPackage() {
        return cateringPackage;
    }

    public void setCateringPackage(String cateringPackage) {
        this.cateringPackage = cateringPackage;
    }

    public int getGuestCount() {
        return guestCount;
    }

    public void setGuestCount(int guestCount) {
        this.guestCount = guestCount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
