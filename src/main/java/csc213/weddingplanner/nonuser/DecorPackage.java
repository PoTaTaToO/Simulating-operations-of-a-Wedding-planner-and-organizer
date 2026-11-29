package csc213.weddingplanner.nonuser;

import java.io.Serializable;

public class DecorPackage implements Serializable {
    private String packageId;
    private String packageName;
    private String description;
    private double basePrice;
    private String includedItems;

    public DecorPackage(String packageId, String packageName, String description,
                        double basePrice, String includedItems) {
        this.packageId = packageId;
        this.packageName = packageName;
        this.description = description;
        this.basePrice = basePrice;
        this.includedItems = includedItems;
    }

    public String getPackageId() { return packageId; }
    public String getPackageName() { return packageName; }
    public String getDescription() { return description; }
    public double getBasePrice() { return basePrice; }
    public String getIncludedItems() { return includedItems; }

    @Override
    public String toString() {
        return packageId + " | " + packageName + " | $" + basePrice;
    }
}
