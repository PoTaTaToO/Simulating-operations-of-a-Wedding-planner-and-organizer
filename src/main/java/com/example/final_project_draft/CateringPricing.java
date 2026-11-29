
package com.example.final_project_draft;

import java.io.Serializable;

public class CateringPricing implements Serializable {

    private static final long serialVersionUID = 1L;

    private String packageName;
    private double pricePerPerson;
    private int minimumGuests;
    private String description;

    public CateringPricing() {
    }

    public CateringPricing(String packageName, double pricePerPerson,
                           int minimumGuests, String description) {
        this.packageName = packageName;
        this.pricePerPerson = pricePerPerson;
        this.minimumGuests = minimumGuests;
        this.description = description;
    }

    public String getPackageName() {
        return packageName;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    public double getPricePerPerson() {
        return pricePerPerson;
    }

    public void setPricePerPerson(double pricePerPerson) {
        this.pricePerPerson = pricePerPerson;
    }

    public int getMinimumGuests() {
        return minimumGuests;
    }

    public void setMinimumGuests(int minimumGuests) {
        this.minimumGuests = minimumGuests;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double calculateTotalPrice(int guests) {
        if (guests < minimumGuests) {
            throw new IllegalArgumentException(
                    "Guest count is below the minimum requirement."
            );
        }

        return pricePerPerson * guests;
    }
}

