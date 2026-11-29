
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import java.io.Serializable;

public class Client implements Serializable {

    private static final long serialVersionUID = 1L;

    private int clientId;
    private String clientName;
    private String phoneNumber;
    private String email;

    private WeddingPlan weddingPlan;

    // Constructor
    public Client(int clientId, String clientName,
                  String phoneNumber, String email) {

        this.clientId = clientId;
        this.clientName = clientName;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    // Validate client information
    public boolean validateClient() {

        return clientId > 0
                && clientName != null
                && !clientName.trim().isEmpty()
                && phoneNumber != null
                && !phoneNumber.trim().isEmpty()
                && email != null
                && email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }

    // Bidirectional association with WeddingPlan
    public void setWeddingPlan(WeddingPlan weddingPlan) {

        this.weddingPlan = weddingPlan;

        if (weddingPlan != null && weddingPlan.getClient() != this) {
            weddingPlan.setClient(this);
        }
    }

    public WeddingPlan getWeddingPlan() {
        return weddingPlan;
    }

    // Display client information
    public String displayClient() {

        String details = "Client ID: " + clientId
                + "\nClient Name: " + clientName
                + "\nPhone Number: " + phoneNumber
                + "\nEmail: " + email;

        if (weddingPlan != null) {
            details += "\n\nWedding Plan:\n"
                    + weddingPlan.displayPlan();
        } else {
            details += "\nWedding Plan: Not created yet";
        }

        return details;
    }

    // Getters and setters
    public int getClientId() {
        return clientId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
