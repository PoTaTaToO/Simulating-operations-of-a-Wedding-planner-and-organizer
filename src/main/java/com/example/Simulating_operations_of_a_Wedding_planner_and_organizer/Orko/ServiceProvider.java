
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

public interface ServiceProvider {

    // Returns the provider's name
    String getProviderName();

    // Returns the service category
    String getServiceCategory();

    // Returns package details
    String getPackageDetails();

    // Checks availability for a particular date
    boolean isAvailable(String eventDate);

    // Assigns the provider to a wedding event
    void assignToEvent(WeddingEvent event);

    // Returns the provider's service cost
    double calculateServiceCost();

    // Displays provider information
    void displayProviderDetails();
}
