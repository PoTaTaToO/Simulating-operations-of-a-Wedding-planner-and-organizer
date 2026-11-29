
package com.example.final_project_draft;

import java.io.Serializable;

public class BasicCateringPackage implements Serializable {

    private static final long serialVersionUID = 1L;

    private String packageName;
    private String description;
    private double price;
    private int servings;

    public BasicCateringPackage() {
    }

    public BasicCateringPackage(String packageName, String description,
                                double price, int servings) {
        this.packageName = packageName;
        this.description = description;
        this.price = price;
        this.servings = servings;
    }

    public String getPackageName() {
        return packageName;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getServings() {
        return servings;
    }

    public void setServings(int servings) {
        this.servings = servings;
    }
}

