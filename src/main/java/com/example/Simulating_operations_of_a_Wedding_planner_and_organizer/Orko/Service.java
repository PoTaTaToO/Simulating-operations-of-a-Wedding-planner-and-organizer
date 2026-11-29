
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

public interface Service {

    String getServiceName();

    double getServiceCost();

    String displayService();

    // Current progress status of the service
    String getProgressStatus();

    // Update service progress
    void updateProgress(String status);

    // Add a follow-up note
    void addFollowUpNote(String note);

    // Retrieve the follow-up note
    String getFollowUpNote();
}
