package com.example.final_project_draft;

import java.io.Serializable;

public class VenuePricing implements Serializable {

    private static final long serialVersionUID = 1L;

    private int pricingId;
    private int venueId;
    private double basePrice;
    private double additionalCharge;
    private double discount;

    public VenuePricing() {
    }

    public VenuePricing(int pricingId, int venueId, double basePrice,
                        double additionalCharge, double discount) {
        this.pricingId = pricingId;
        this.venueId = venueId;
        this.basePrice = basePrice;
        this.additionalCharge = additionalCharge;
        this.discount = discount;
    }

    public int getPricingId() {
        return pricingId;
    }

    public void setPricingId(int pricingId) {
        this.pricingId = pricingId;
    }

    public int getVenueId() {
        return venueId;
    }

    public void setVenueId(int venueId) {
        this.venueId = venueId;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }

    public double getAdditionalCharge() {
        return additionalCharge;
    }

    public void setAdditionalCharge(double additionalCharge) {
        this.additionalCharge = additionalCharge;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double calculateTotalPrice() {
        return Math.max(0, basePrice + additionalCharge - discount);
    }
}
