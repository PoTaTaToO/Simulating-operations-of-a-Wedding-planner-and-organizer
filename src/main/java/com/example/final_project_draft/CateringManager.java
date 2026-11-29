
package com.example.final_project_draft;

import java.io.Serializable;

public class CateringManager implements Serializable {

    private static final long serialVersionUID = 1L;

    private String managerId;
    private String managerName;
    private String email;
    private String phoneNumber;

    public CateringManager() {
    }

    public CateringManager(String managerId, String managerName,
                           String email, String phoneNumber) {
        this.managerId = managerId;
        this.managerName = managerName;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public String getManagerId() {
        return managerId;
    }

    public void setManagerId(String managerId) {
        this.managerId = managerId;
    }

    public String getManagerName() {
        return managerName;
    }

    public void setManagerName(String managerName) {
        this.managerName = managerName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}

