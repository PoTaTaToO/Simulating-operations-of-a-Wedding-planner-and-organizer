

package com.example.final_project_draft;

import java.util.ArrayList;
import java.util.List;

public class MenuManagement {

    private final List<MenuItem> menuItems = new ArrayList<>();

    public void addMenuItem(MenuItem item) {
        if (item != null && getMenuItem(item.getItemName()) == null) {
            menuItems.add(item);
        }
    }

    public boolean removeMenuItem(String itemName) {
        if (itemName == null || itemName.trim().isEmpty()) {
            return false;
        }

        return menuItems.removeIf(
                item -> item.getItemName().equalsIgnoreCase(itemName.trim())
        );
    }

    public MenuItem getMenuItem(String itemName) {
        if (itemName == null || itemName.trim().isEmpty()) {
            return null;
        }

        for (MenuItem item : menuItems) {
            if (item.getItemName().equalsIgnoreCase(itemName.trim())) {
                return item;
            }
        }

        return null;
    }

    public List<MenuItem> getAllMenuItems() {
        return new ArrayList<>(menuItems);
    }

    public void updateMenuItem(MenuItem updatedItem) {
        if (updatedItem == null || updatedItem.getItemName() == null) {
            return;
        }

        for (int i = 0; i < menuItems.size(); i++) {
            if (menuItems.get(i).getItemName()
                    .equalsIgnoreCase(updatedItem.getItemName())) {

                menuItems.set(i, updatedItem);
                return;
            }
        }
    }

    public void clearMenu() {
        menuItems.clear();
    }
}
