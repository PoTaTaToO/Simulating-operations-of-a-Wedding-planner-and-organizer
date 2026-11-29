
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko.util.BinaryFileManager;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;

import javafx.scene.Parent;
import javafx.scene.Scene;

import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;

import java.util.ArrayList;
import java.util.List;

public class PlannerDashboardViewController {

    @FXML private TableView<WeddingPlan> planTable;

    @FXML private TableColumn<WeddingPlan, Integer> planIdColumn;
    @FXML private TableColumn<WeddingPlan, String> planClientNameColumn;
    @FXML private TableColumn<WeddingPlan, String> planWeddingTypeColumn;
    @FXML private TableColumn<WeddingPlan, String> planDateColumn;
    @FXML private TableColumn<WeddingPlan, Integer> planGuestsColumn;
    @FXML private TableColumn<WeddingPlan, String> planLocationColumn;
    @FXML private TableColumn<WeddingPlan, Double> planBudgetColumn;

    @FXML private TableView<WeddingEvent> eventTable;

    @FXML private TableColumn<WeddingEvent, Integer> eventIdColumn;
    @FXML private TableColumn<WeddingEvent, String> eventNameColumn;
    @FXML private TableColumn<WeddingEvent, String> eventDateColumn;
    @FXML private TableColumn<WeddingEvent, String> locationColumn;
    @FXML private TableColumn<WeddingEvent, Double> budgetColumn;

    @FXML private Label statusLabel;

    private final ObservableList<WeddingPlan> acceptedPlanList =
            FXCollections.observableArrayList();

    private final ObservableList<WeddingEvent> eventList =
            FXCollections.observableArrayList();

    private static final String EVENT_FILE =
            "data/wedding_events.dat";

    private static final String CLIENT_FILE =
            "data/current_client.dat";

    private static final String PLAN_FILE =
            "data/wedding_plans.dat";


    @FXML
    public void initialize() {

        setupPlanTable();
        setupEventTable();

        planTable.setItems(acceptedPlanList);
        eventTable.setItems(eventList);

        planTable.getSelectionModel().setSelectionMode(
                javafx.scene.control.SelectionMode.SINGLE
        );

        eventTable.getSelectionModel().setSelectionMode(
                javafx.scene.control.SelectionMode.SINGLE
        );

        loadAcceptedPlans();
        loadEvents();

        planTable.getSelectionModel()
                .selectedItemProperty()
                .addListener((observable, oldValue, newValue) -> {

                    if (newValue != null) {
                        showMessage(
                                "Selected Plan ID: "
                                        + newValue.getPlanId()
                        );
                    }
                });

        eventTable.getSelectionModel()
                .selectedItemProperty()
                .addListener((observable, oldValue, newValue) -> {

                    if (newValue != null) {
                        showMessage(
                                "Selected Event ID: "
                                        + newValue.getEventId()
                        );
                    }
                });
    }


    private void setupPlanTable() {

        planIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("planId")
        );

        planWeddingTypeColumn.setCellValueFactory(
                new PropertyValueFactory<>("weddingType")
        );

        planDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("weddingDate")
        );

        planGuestsColumn.setCellValueFactory(
                new PropertyValueFactory<>("expectedGuests")
        );

        planLocationColumn.setCellValueFactory(
                new PropertyValueFactory<>("location")
        );

        planBudgetColumn.setCellValueFactory(
                new PropertyValueFactory<>("estimatedBudget")
        );

        planClientNameColumn.setCellValueFactory(cellData -> {

            WeddingPlan plan = cellData.getValue();

            if (plan != null && plan.getClient() != null) {
                return new SimpleStringProperty(
                        plan.getClient().getClientName()
                );
            }

            return new SimpleStringProperty("Not available");
        });
    }


    private void setupEventTable() {

        eventIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("eventId")
        );

        eventNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("eventName")
        );

        eventDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("eventDate")
        );

        locationColumn.setCellValueFactory(
                new PropertyValueFactory<>("location")
        );

        budgetColumn.setCellValueFactory(
                new PropertyValueFactory<>("eventBudget")
        );
    }


    private void loadAcceptedPlans() {

        acceptedPlanList.clear();

        try {

            Client currentClient = null;
            WeddingPlan currentPlan = null;

            File clientFile = new File(CLIENT_FILE);

            if (clientFile.exists()) {

                Object clientObject =
                        BinaryFileManager.loadObject(CLIENT_FILE);

                if (clientObject instanceof Client) {

                    currentClient = (Client) clientObject;

                    currentPlan = currentClient.getWeddingPlan();
                }
            }

            if (currentPlan == null) {

                File planFile = new File(PLAN_FILE);

                if (planFile.exists()) {

                    Object planObject =
                            BinaryFileManager.loadObject(PLAN_FILE);

                    currentPlan = extractWeddingPlan(planObject);
                }
            }

            if (currentPlan == null) {

                showMessage("No client wedding plan found.");
                return;
            }

            if (currentClient != null) {

                currentClient.setWeddingPlan(currentPlan);

            } else if (currentPlan.getClient() != null) {

                currentClient = currentPlan.getClient();
            }

            if (currentPlan.getClient() == null
                    && currentClient != null) {

                currentPlan.setClient(currentClient);
            }

            if ("Accepted".equalsIgnoreCase(
                    currentPlan.getReviewStatus())) {

                acceptedPlanList.add(currentPlan);

                planTable.refresh();

                if (!acceptedPlanList.isEmpty()) {
                    planTable.getSelectionModel().selectFirst();
                }

                showMessage(
                        "Accepted client plan loaded successfully."
                );

            } else {

                showMessage(
                        "No accepted client plan available. "
                                + "Please accept the plan from Client Requirements."
                );
            }

        } catch (Exception e) {

            showMessage(
                    "Could not load accepted plans: "
                            + e.getMessage()
            );

            e.printStackTrace();
        }
    }


    private WeddingPlan extractWeddingPlan(Object object) {

        if (object instanceof WeddingPlan) {
            return (WeddingPlan) object;
        }

        if (object instanceof List<?>) {

            List<?> list = (List<?>) object;

            for (Object item : list) {

                if (item instanceof WeddingPlan) {

                    WeddingPlan plan = (WeddingPlan) item;

                    if ("Accepted".equalsIgnoreCase(
                            plan.getReviewStatus())) {

                        return plan;
                    }
                }
            }
        }

        return null;
    }


    private void loadEvents() {

        eventList.clear();

        try {

            File file = new File(EVENT_FILE);

            if (!file.exists()) {

                eventTable.refresh();

                showMessage(
                        "No wedding events found. Create an event from an accepted plan."
                );

                return;
            }

            List<?> loaded =
                    BinaryFileManager.loadList(EVENT_FILE);

            if (loaded != null) {

                for (Object object : loaded) {

                    if (object instanceof WeddingEvent) {

                        eventList.add((WeddingEvent) object);
                    }
                }
            }

            /*
             * Ensure TableView uses the current ObservableList.
             */
            eventTable.setItems(eventList);

            eventTable.refresh();

            /*
             * Automatically select the first available event.
             */
            if (!eventList.isEmpty()) {

                eventTable.getSelectionModel().clearSelection();

                eventTable.getSelectionModel().selectFirst();

                eventTable.scrollTo(0);

                showMessage(
                        eventList.size()
                                + " wedding event(s) loaded successfully."
                );

            } else {

                showMessage(
                        "No wedding events available in the event file."
                );
            }

        } catch (Exception e) {

            showMessage(
                    "Could not load events: " + e.getMessage()
            );

            e.printStackTrace();
        }
    }


    private boolean saveEvents() {

        try {

            File folder = new File("data");

            if (!folder.exists() && !folder.mkdirs()) {

                showMessage("Could not create data folder.");
                return false;
            }

            BinaryFileManager.saveList(
                    EVENT_FILE,
                    new ArrayList<>(eventList)
            );

            return true;

        } catch (Exception e) {

            showMessage(
                    "Could not save events: " + e.getMessage()
            );

            e.printStackTrace();

            return false;
        }
    }


    @FXML
    public void handleCreateEvent() {

        WeddingPlan selectedPlan =
                planTable.getSelectionModel().getSelectedItem();

        if (selectedPlan == null) {

            showMessage(
                    "Please select an accepted client plan first."
            );

            return;
        }

        if (!"Accepted".equalsIgnoreCase(
                selectedPlan.getReviewStatus())) {

            showMessage(
                    "Only accepted plans can create wedding events."
            );

            return;
        }

        /*
         * Reload events before checking for duplicates.
         */
        loadEvents();

        for (WeddingEvent existingEvent : eventList) {

            if (existingEvent.getSourcePlanId()
                    == selectedPlan.getPlanId()) {

                eventTable.getSelectionModel().select(existingEvent);

                eventTable.scrollTo(existingEvent);

                eventTable.refresh();

                showMessage(
                        "An event has already been created from this plan. "
                                + "Event ID: "
                                + existingEvent.getEventId()
                                + ". The event is selected below."
                );

                return;
            }
        }

        try {

            if (!selectedPlan.validateWeddingPlan()) {

                showMessage(
                        "The selected wedding plan contains invalid information."
                );

                return;
            }

            String weddingDate =
                    selectedPlan.getWeddingDate();

            for (Service service :
                    selectedPlan.getSelectedServices()) {

                if (service instanceof ServiceProvider) {

                    ServiceProvider provider =
                            (ServiceProvider) service;

                    if (!provider.isAvailable(weddingDate)) {

                        showMessage(
                                provider.getProviderName()
                                        + " is not available on "
                                        + weddingDate
                        );

                        return;
                    }
                }
            }

            int newEventId = generateEventId();

            String eventName =
                    selectedPlan.getWeddingType() + " Wedding";

            WeddingEvent newEvent = new WeddingEvent(
                    newEventId,
                    eventName,
                    weddingDate,
                    selectedPlan.getLocation(),
                    selectedPlan.getExpectedGuests(),
                    selectedPlan.getEstimatedBudget()
            );

            newEvent.setSourcePlanId(
                    selectedPlan.getPlanId()
            );

            if (selectedPlan.getClient() != null) {

                newEvent.setCoupleName(
                        selectedPlan.getClient().getClientName()
                );
            }

            for (Service service :
                    selectedPlan.getSelectedServices()) {

                if (service instanceof ServiceProvider) {

                    newEvent.assignServiceProvider(
                            (ServiceProvider) service
                    );
                }
            }

            if (!newEvent.validateWeddingEvent()) {

                showMessage(
                        "Generated wedding event is invalid."
                );

                return;
            }

            eventList.add(newEvent);

            if (!saveEvents()) {

                eventList.remove(newEvent);
                eventTable.refresh();

                return;
            }

            eventTable.setItems(eventList);
            eventTable.refresh();

            /*
             * Select and display the newly created event.
             */
            eventTable.getSelectionModel().clearSelection();

            eventTable.getSelectionModel().select(newEvent);

            eventTable.scrollTo(newEvent);

            showMessage(
                    "Wedding Event created successfully! "
                            + "Event ID: " + newEventId
                            + " | Source Plan ID: "
                            + selectedPlan.getPlanId()
            );

        } catch (Exception e) {

            showMessage(
                    "Could not create wedding event: "
                            + e.getMessage()
            );

            e.printStackTrace();
        }
    }


    private int generateEventId() {

        int newId = 1;

        for (WeddingEvent event : eventList) {

            if (event != null && event.getEventId() >= newId) {

                newId = event.getEventId() + 1;
            }
        }

        return newId;
    }


    @FXML
    public void handleDeleteEvent() {

        WeddingEvent selected =
                getSelectedEvent();

        if (selected == null) {
            return;
        }

        eventList.remove(selected);

        if (!saveEvents()) {

            eventList.add(selected);

            eventTable.refresh();

            return;
        }

        eventTable.refresh();

        if (!eventList.isEmpty()) {
            eventTable.getSelectionModel().selectFirst();
        }

        showMessage("Wedding event deleted successfully.");
    }


    @FXML
    public void handleRefresh() {

        loadAcceptedPlans();
        loadEvents();

        showMessage(
                "Accepted plans and wedding events refreshed."
        );
    }


    private WeddingEvent getSelectedEvent() {

        WeddingEvent selected =
                eventTable.getSelectionModel().getSelectedItem();

        /*
         * If no row is selected, automatically select the first event.
         */
        if (selected == null && !eventList.isEmpty()) {

            eventTable.getSelectionModel().selectFirst();

            selected =
                    eventTable.getSelectionModel().getSelectedItem();
        }

        if (selected == null) {

            showMessage(
                    "No wedding event available. Please create or refresh an event first."
            );
        }

        return selected;
    }


    private void openEventScreen(String fxmlFile) {

        WeddingEvent selected = getSelectedEvent();

        if (selected == null) {
            return;
        }

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(fxmlFile)
            );

            Parent root = loader.load();

            Object controller = loader.getController();

            if (controller instanceof ActivityManagementController) {

                ((ActivityManagementController) controller)
                        .setWeddingEvent(selected);

            } else if (controller instanceof StaffManagementController) {

                ((StaffManagementController) controller)
                        .setWeddingEvent(selected);

            } else if (controller instanceof ServiceProgressController) {

                ((ServiceProgressController) controller)
                        .setWeddingEvent(selected);

            } else if (controller instanceof ExpenseManagementController) {

                ((ExpenseManagementController) controller)
                        .setWeddingEvent(selected);
            }

            Stage stage = new Stage();

            stage.setTitle("Wedding Planner Management");
            stage.setScene(new Scene(root));
            stage.show();

        } catch (Exception e) {

            showMessage(
                    "Could not open screen: " + e.getMessage()
            );

            e.printStackTrace();
        }
    }


    @FXML
    public void handleOpenActivityManagement() {

        openEventScreen("ActivityManagementView.fxml");
    }


    @FXML
    public void handleOpenStaffManagement() {

        openEventScreen("StaffManagementView.fxml");
    }


    @FXML
    public void handleOpenServiceProgress() {

        openEventScreen("ServiceProgressView.fxml");
    }


    @FXML
    public void handleOpenExpenseManagement() {

        openEventScreen("ExpenseManagementView.fxml");
    }


    @FXML
    public void handleOpenClientRequirements() {

        openIndependentScreen("ClientRequirementsView.fxml");
    }


    @FXML
    public void handleOpenWeddingReport() {

        openIndependentScreen("WeddingReportView.fxml");
    }


    private void openIndependentScreen(String fxmlFile) {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(fxmlFile)
            );

            Parent root = loader.load();

            Stage stage = new Stage();

            stage.setTitle("Wedding Planner");
            stage.setScene(new Scene(root));
            stage.show();

        } catch (Exception e) {

            showMessage(
                    "Could not open screen: " + e.getMessage()
            );

            e.printStackTrace();
        }
    }


    @FXML
    public void handleLogout() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("LoginView.fxml")
            );

            Parent root = loader.load();

            Stage stage =
                    (Stage) statusLabel.getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle("Wedding Planner Login");
            stage.show();

        } catch (Exception e) {

            showMessage(
                    "Could not logout: " + e.getMessage()
            );

            e.printStackTrace();
        }
    }


    private void showMessage(String message) {

        if (statusLabel != null) {
            statusLabel.setText(message);
        }
    }
}
