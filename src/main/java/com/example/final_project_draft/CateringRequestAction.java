
package com.example.final_project_draft;

import java.io.Serializable;

public class CateringRequestAction implements Serializable {

    private static final long serialVersionUID = 1L;

    private String requestId;
    private String customerName;
    private String packageName;
    private String action;
    private String actionDate;
    private String remarks;

    public CateringRequestAction() {
    }

    public CateringRequestAction(String requestId, String customerName,
                                 String packageName, String action,
                                 String actionDate, String remarks) {
        this.requestId = requestId;
        this.customerName = customerName;
        this.packageName = packageName;
        this.action = action;
        this.actionDate = actionDate;
        this.remarks = remarks;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getPackageName() {
        return packageName;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getActionDate() {
        return actionDate;
    }

    public void setActionDate(String actionDate) {
        this.actionDate = actionDate;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}

