
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import java.util.ArrayList;
import java.util.List;

public class WeddingEvent extends Event {

    private static final long serialVersionUID = 1L;

    private double eventBudget;
    private String eventStatus;

    // Identifies the Client Plan used to create this event.
    // -1 means the event was not created from a Client Plan.
    private int sourcePlanId = -1;

    private List<Activity> activities;
    private List<Staff> staffMembers;
    private List<ServiceProvider> serviceProviders;
    private List<Expense> expenses;


    public WeddingEvent(int eventId, String eventName,
                        String eventDate, String location,
                        double eventBudget) {

        super(eventId, eventName, eventDate, location);

        this.eventBudget = eventBudget;
        this.eventStatus = "Planned";

        initializeLists();
    }


    public WeddingEvent(int eventId, String eventName,
                        String eventDate, String location,
                        int guestCount, double eventBudget) {

        super(eventId, eventName, eventDate,
                location, guestCount);

        this.eventBudget = eventBudget;
        this.eventStatus = "Planned";

        initializeLists();
    }


    private void initializeLists() {

        activities = new ArrayList<>();
        staffMembers = new ArrayList<>();
        serviceProviders = new ArrayList<>();
        expenses = new ArrayList<>();
    }


    @Override
    public String getEventType() {

        return "Wedding Event";
    }


    @Override
    public boolean collectAndValidateDetails() {

        return validateWeddingEvent();
    }


    public boolean validateWeddingEvent() {

        return validateEventDetails()
                && eventBudget >= 0;
    }


    // ---------------- SOURCE PLAN ----------------

    public int getSourcePlanId() {

        return sourcePlanId;
    }


    public void setSourcePlanId(int sourcePlanId) {

        if (sourcePlanId < -1) {

            throw new IllegalArgumentException(
                    "Invalid source plan ID."
            );
        }

        this.sourcePlanId = sourcePlanId;
    }


    // ---------------- ACTIVITY MANAGEMENT ----------------

    public void addActivity(Activity activity) {

        if (activity == null || !activity.validateActivity()) {

            throw new IllegalArgumentException(
                    "Invalid activity details."
            );
        }

        activities.add(activity);
    }


    public void addActivity(int activityId, String activityName,
                            String activityDate, String description) {

        Activity activity = new Activity(
                activityId,
                activityName,
                activityDate,
                "12:00",
                getLocation(),
                description
        );

        addActivity(activity);
    }


    public void removeActivity(Activity activity) {

        activities.remove(activity);
    }


    public List<Activity> getActivities() {

        return activities;
    }


    // ---------------- STAFF MANAGEMENT ----------------

    public void addStaff(Staff staff) {

        if (staff == null || !staff.validateStaff()) {

            throw new IllegalArgumentException(
                    "Invalid staff details."
            );
        }

        staffMembers.add(staff);
    }


    public void removeStaff(Staff staff) {

        staffMembers.remove(staff);
    }


    public List<Staff> getStaffMembers() {

        return staffMembers;
    }


    // ---------------- SERVICE PROVIDER MANAGEMENT ----------------

    public void assignServiceProvider(ServiceProvider provider) {

        if (provider == null) {

            throw new IllegalArgumentException(
                    "Service provider cannot be null."
            );
        }

        provider.assignToEvent(this);

        if (!serviceProviders.contains(provider)) {

            serviceProviders.add(provider);
        }
    }


    /*
     * Used by WeddingService to add itself to the event
     * without calling assignServiceProvider again.
     */

    void addServiceProviderReference(ServiceProvider provider) {

        if (provider != null
                && !serviceProviders.contains(provider)) {

            serviceProviders.add(provider);
        }
    }


    public void removeServiceProvider(ServiceProvider provider) {

        serviceProviders.remove(provider);
    }


    public List<ServiceProvider> getServiceProviders() {

        return serviceProviders;
    }


    // ---------------- EXPENSE MANAGEMENT ----------------

    public void addExpense(Expense expense) {

        if (expense == null || !expense.validateExpense()) {

            throw new IllegalArgumentException(
                    "Invalid expense details."
            );
        }

        expenses.add(expense);
    }


    public void removeExpense(Expense expense) {

        expenses.remove(expense);
    }


    public List<Expense> getExpenses() {

        return expenses;
    }


    // ---------------- BUDGET MANAGEMENT ----------------

    public void setBudget(double budget) {

        if (budget < 0) {

            throw new IllegalArgumentException(
                    "Budget cannot be negative."
            );
        }

        this.eventBudget = budget;
    }


    public void setBudget(double budget, String status) {

        setBudget(budget);
        setEventStatus(status);
    }


    public double getEventBudget() {

        return eventBudget;
    }


    public void setEventBudget(double eventBudget) {

        setBudget(eventBudget);
    }


    public double calculateCost() {

        double total = 0;

        for (Expense expense : expenses) {

            total += expense.calculateCost();
        }

        return total;
    }


    public double getRemainingBudget() {

        return eventBudget - calculateCost();
    }


    // ---------------- EVENT STATUS ----------------

    public String getEventStatus() {

        return eventStatus;
    }


    public void setEventStatus(String eventStatus) {

        if (eventStatus == null
                || eventStatus.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Event status cannot be empty."
            );
        }

        this.eventStatus = eventStatus;
    }


    // ---------------- DISPLAY DETAILS ----------------

    @Override
    public String displayDetails() {

        return super.displayDetails()
                + "\nEvent Type: " + getEventType()
                + "\nSource Plan ID: " + sourcePlanId
                + "\nEvent Budget: " + eventBudget
                + "\nTotal Expenses: " + calculateCost()
                + "\nRemaining Budget: " + getRemainingBudget()
                + "\nEvent Status: " + eventStatus
                + "\nTotal Activities: " + activities.size()
                + "\nTotal Staff: " + staffMembers.size()
                + "\nTotal Service Providers: " + serviceProviders.size();
    }
}
