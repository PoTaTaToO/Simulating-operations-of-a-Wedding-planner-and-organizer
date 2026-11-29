package csc213.weddingplanner.nonuser;

import java.io.Serializable;

public class MediaEquipment implements Serializable {
    private String equipmentId;
    private String type;
    private String model;
    private boolean available;

    public MediaEquipment(String equipmentId, String type, String model, boolean available) {
        this.equipmentId = equipmentId;
        this.type = type;
        this.model = model;
        this.available = available;
    }

    public String getEquipmentId() { return equipmentId; }
    public String getType() { return type; }
    public String getModel() { return model; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public String toString() {
        return equipmentId + " - " + model + " (" + (available ? "Available" : "Assigned") + ")";
    }
}
