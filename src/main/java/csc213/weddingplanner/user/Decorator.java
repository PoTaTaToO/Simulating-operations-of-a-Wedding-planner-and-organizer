package csc213.weddingplanner.user;

public class Decorator extends User {
    private String studioTitle;

    public Decorator(String id, String name, String studioTitle) {
        super(id, name, "User-5: Decorator");
        this.studioTitle = studioTitle;
    }

    public String getStudioTitle() { return studioTitle; }
}
