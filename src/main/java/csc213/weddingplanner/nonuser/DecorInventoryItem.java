package csc213.weddingplanner.nonuser;

import java.io.Serializable;

public class DecorInventoryItem implements Serializable {
    private String itemId;
    private String itemName;
    private int quantity;
    private String condition;

    public DecorInventoryItem(String itemId, String itemName, int quantity, String condition) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.quantity = quantity;
        this.condition = condition;
    }

    public String getItemId() { return itemId; }
    public String getItemName() { return itemName; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public String getCondition() { return condition; }
    public void setCondition(String condition) { this.condition = condition; }

    @Override
    public String toString() {
        return itemId + " - " + itemName + " (Qty: " + quantity + ")";
    }
}
