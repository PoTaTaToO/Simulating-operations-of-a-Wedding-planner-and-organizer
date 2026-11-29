
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import java.io.Serializable;

public class Staff implements Serializable {

    private static final long serialVersionUID = 1L;

    private int staffId;
    private String staffName;
    private String staffRole;
    private String responsibility;
    private String contactNumber;

    // Existing four-parameter constructor
    public Staff(int staffId, String staffName,
                 String staffRole, String responsibility) {

        this(staffId, staffName, staffRole,
                responsibility, "");
    }

    // Full constructor
    public Staff(int staffId, String staffName,
                 String staffRole, String responsibility,
                 String contactNumber) {

        this.staffId = staffId;
        this.staffName = staffName;
        this.staffRole = staffRole;
        this.responsibility = responsibility;
        this.contactNumber = contactNumber;
    }

    // Validate staff information
    public boolean validateStaff() {

        return staffId > 0
                && staffName != null
                && !staffName.trim().isEmpty()
                && staffRole != null
                && !staffRole.trim().isEmpty()
                && responsibility != null
                && !responsibility.trim().isEmpty();
    }

    // Display staff information
    public String displayStaff() {

        return "Staff ID: " + staffId
                + "\nStaff Name: " + staffName
                + "\nRole: " + staffRole
                + "\nResponsibility: " + responsibility
                + "\nContact Number: " + contactNumber;
    }

    // Getters and setters
    public int getStaffId() {
        return staffId;
    }

    public void setStaffId(int staffId) {
        this.staffId = staffId;
    }

    public String getStaffName() {
        return staffName;
    }

    public void setStaffName(String staffName) {
        this.staffName = staffName;
    }

    public String getStaffRole() {
        return staffRole;
    }

    public void setStaffRole(String staffRole) {
        this.staffRole = staffRole;
    }

    public String getResponsibility() {
        return responsibility;
    }

    public void setResponsibility(String responsibility) {
        this.responsibility = responsibility;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }
}
