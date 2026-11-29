
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

public class Activity implements Serializable {

    private static final long serialVersionUID = 1L;

    private int activityId;
    private String activityName;
    private String activityDate;
    private String activityTime;
    private String activityLocation;
    private String description;

    // Existing four-parameter constructor
    public Activity(int activityId, String activityName,
                    String activityDate, String description) {

        this(activityId, activityName, activityDate,
                "12:00", "Not specified", description);
    }

    // Full constructor
    public Activity(int activityId, String activityName,
                    String activityDate, String activityTime,
                    String activityLocation, String description) {

        this.activityId = activityId;
        this.activityName = activityName;
        this.activityDate = activityDate;
        this.activityTime = activityTime;
        this.activityLocation = activityLocation;
        this.description = description;
    }

    // Validate activity information
    public boolean validateActivity() {

        if (activityId <= 0
                || activityName == null
                || activityName.trim().isEmpty()
                || activityDate == null
                || activityDate.trim().isEmpty()
                || activityTime == null
                || activityTime.trim().isEmpty()
                || activityLocation == null
                || activityLocation.trim().isEmpty()) {

            return false;
        }

        try {
            LocalDate.parse(activityDate);
            LocalTime.parse(activityTime);
            return true;

        } catch (Exception e) {
            return false;
        }
    }

    // Display activity information
    public String displayActivity() {

        return "Activity ID: " + activityId
                + "\nActivity Name: " + activityName
                + "\nDate: " + activityDate
                + "\nTime: " + activityTime
                + "\nLocation: " + activityLocation
                + "\nDescription: " + description;
    }

    // Getters and setters
    public int getActivityId() {
        return activityId;
    }

    public void setActivityId(int activityId) {
        this.activityId = activityId;
    }

    public String getActivityName() {
        return activityName;
    }

    public void setActivityName(String activityName) {
        this.activityName = activityName;
    }

    public String getActivityDate() {
        return activityDate;
    }

    public void setActivityDate(String activityDate) {
        this.activityDate = activityDate;
    }

    public String getActivityTime() {
        return activityTime;
    }

    public void setActivityTime(String activityTime) {
        this.activityTime = activityTime;
    }

    public String getActivityLocation() {
        return activityLocation;
    }

    public void setActivityLocation(String activityLocation) {
        this.activityLocation = activityLocation;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
