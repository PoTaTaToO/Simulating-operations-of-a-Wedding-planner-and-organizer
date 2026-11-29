
package com.example.final_project_draft;

import java.io.Serializable;

public class PremiumCateringPackage extends CateringPackage implements Serializable {

    private static final long serialVersionUID = 1L;

    private boolean includesDecoration;
    private boolean includesPhotography;
    private boolean includesLiveMusic;

    public PremiumCateringPackage() {
        super();
    }

    public PremiumCateringPackage(int packageId, String packageName,
                                  String description, double price,
                                  int guestCapacity,
                                  boolean includesDecoration,
                                  boolean includesPhotography,
                                  boolean includesLiveMusic) {

        super(
                String.valueOf(packageId),
                packageName,
                description,
                price,
                guestCapacity
        );

        this.includesDecoration = includesDecoration;
        this.includesPhotography = includesPhotography;
        this.includesLiveMusic = includesLiveMusic;
    }

    public boolean isIncludesDecoration() {
        return includesDecoration;
    }

    public void setIncludesDecoration(boolean includesDecoration) {
        this.includesDecoration = includesDecoration;
    }

    public boolean isIncludesPhotography() {
        return includesPhotography;
    }

    public void setIncludesPhotography(boolean includesPhotography) {
        this.includesPhotography = includesPhotography;
    }

    public boolean isIncludesLiveMusic() {
        return includesLiveMusic;
    }

    public void setIncludesLiveMusic(boolean includesLiveMusic) {
        this.includesLiveMusic = includesLiveMusic;
    }
}
