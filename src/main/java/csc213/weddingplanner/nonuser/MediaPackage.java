package csc213.weddingplanner.nonuser;

import java.io.Serializable;

public class MediaPackage implements Serializable {
    private String packageId;
    private String title;
    private int coverageHours;
    private int shooterCount;
    private String deliverables;
    private double price;

    public MediaPackage(String packageId, String title, int coverageHours,
                        int shooterCount, String deliverables, double price) {
        this.packageId = packageId;
        this.title = title;
        this.coverageHours = coverageHours;
        this.shooterCount = shooterCount;
        this.deliverables = deliverables;
        this.price = price;
    }

    public String getPackageId() { return packageId; }
    public String getTitle() { return title; }
    public int getCoverageHours() { return coverageHours; }
    public int getShooterCount() { return shooterCount; }
    public String getDeliverables() { return deliverables; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return packageId + " | " + title + " | $" + price;
    }
}
