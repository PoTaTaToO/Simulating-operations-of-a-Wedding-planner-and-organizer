
package com.example.final_project_draft;

import java.io.Serializable;

public class PreparationTask implements Serializable {

    private static final long serialVersionUID = 1L;

    private String taskId;
    private String taskName;
    private String eventName;
    private String assignedTo;
    private String status;

    public PreparationTask() {
    }

    public PreparationTask(String taskId,
                           String taskName,
                           String eventName,
                           String assignedTo,
                           String status) {

        this.taskId = taskId;
        this.taskName = taskName;
        this.eventName = eventName;
        this.assignedTo = assignedTo;
        this.status = status;
    }

    public String getTaskId() {
        return taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public String getAssignedTo() {
        return assignedTo;
    }

    public void setAssignedTo(String assignedTo) {
        this.assignedTo = assignedTo;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
