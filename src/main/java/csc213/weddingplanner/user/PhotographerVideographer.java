package csc213.weddingplanner.user;

public class PhotographerVideographer extends User {
    private String agencyName;

    public PhotographerVideographer(String id, String name, String agencyName) {
        super(id, name, "User-6: Photographer / Videographer");
        this.agencyName = agencyName;
    }

    public String getAgencyName() { return agencyName; }
}
