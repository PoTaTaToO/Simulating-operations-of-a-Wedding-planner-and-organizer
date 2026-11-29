
package com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko;

import com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko.util.BinaryFileManager;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;

public class ClientDashboardViewController {

    @FXML private TextField clientIdField;
    @FXML private TextField clientNameField;
    @FXML private TextField phoneField;
    @FXML private TextField emailField;
    @FXML private DatePicker weddingDatePicker;
    @FXML private TextField guestCountField;
    @FXML private TextField budgetField;
    @FXML private TextArea planDetailsArea;
    @FXML private Label messageLabel;

    private Client currentClient;
    private WeddingPlan currentPlan;

    private static final String CLIENT_FILE =
            "data/current_client.dat";

    private static final String PLAN_FILE =
            "data/wedding_plans.dat";

    @FXML
    public void initialize() {
        loadClientData();
    }

    @FXML
    public void loadClientData() {

        try {
            currentClient =
                    BinaryFileManager.loadObject(CLIENT_FILE);

            if (currentClient != null) {
                clientIdField.setText(
                        String.valueOf(currentClient.getClientId()));

                clientNameField.setText(
                        currentClient.getClientName());

                phoneField.setText(
                        currentClient.getPhoneNumber());

                emailField.setText(
                        currentClient.getEmail());
            }

            clientIdField.setEditable(true);

            currentPlan =
                    BinaryFileManager.loadObject(PLAN_FILE);

            if (currentPlan != null) {

                if (currentClient != null) {
                    currentPlan.setClient(currentClient);
                }

                displayPlanDetails();
            }

        } catch (Exception e) {
            showMessage(
                    "Could not load data: " + e.getMessage());

            e.printStackTrace();
        }
    }

    private boolean readClientInformation() {

        try {
            String idText = clientIdField.getText().trim();
            String name = clientNameField.getText().trim();
            String phone = phoneField.getText().trim();
            String email = emailField.getText().trim();

            if (idText.isEmpty() || name.isEmpty()
                    || phone.isEmpty() || email.isEmpty()) {

                showMessage(
                        "Please enter all client information.");

                return false;
            }

            int clientId = Integer.parseInt(idText);

            if (clientId <= 0) {
                showMessage(
                        "Client ID must be greater than zero.");

                return false;
            }

            currentClient =
                    new Client(clientId, name, phone, email);

            return true;

        } catch (NumberFormatException e) {

            showMessage(
                    "Please enter a valid numeric Client ID.");

            return false;
        }
    }

    @FXML
    public void handleCreatePlan() {

        try {
            if (!readClientInformation()) {
                return;
            }

            if (weddingDatePicker.getValue() == null) {
                showMessage("Please select a wedding date.");
                return;
            }

            int guests = Integer.parseInt(
                    guestCountField.getText().trim());

            double budget = Double.parseDouble(
                    budgetField.getText().trim());

            if (guests <= 0 || budget <= 0) {
                showMessage(
                        "Guest count and budget must be positive.");
                return;
            }

            int planId =
                    (int) (System.currentTimeMillis() % 1000000000);

            currentPlan = new WeddingPlan(
                    planId,
                    "Traditional",
                    weddingDatePicker.getValue().toString(),
                    guests,
                    "Not specified",
                    "No preferences added",
                    budget
            );

            currentPlan.setClient(currentClient);

            ensureDataFolder();

            BinaryFileManager.saveObject(
                    CLIENT_FILE, currentClient);

            savePlan();

            showMessage(
                    "Wedding Plan created successfully. Plan ID: "
                            + planId);

        } catch (NumberFormatException e) {

            showMessage(
                    "Enter valid numeric values for Client ID, guests and budget.");

        } catch (Exception e) {

            showMessage(
                    "Could not create plan: " + e.getMessage());

            e.printStackTrace();
        }
    }

    @FXML
    public void handleUpdateWeddingDate() {

        if (currentPlan == null) {
            showMessage(
                    "Create or load a wedding plan first.");
            return;
        }

        if (weddingDatePicker.getValue() == null) {
            showMessage("Please select a wedding date.");
            return;
        }

        try {
            currentPlan.updatePlan(
                    weddingDatePicker.getValue().toString(),
                    currentPlan.getExpectedGuests());

            savePlan();

            showMessage(
                    "Wedding date updated successfully.");

        } catch (Exception e) {
            showMessage(
                    "Could not update date: " + e.getMessage());

            e.printStackTrace();
        }
    }

    @FXML
    public void handleUpdateGuestCount() {

        if (currentPlan == null) {
            showMessage(
                    "Create or load a wedding plan first.");
            return;
        }

        try {
            int guests = Integer.parseInt(
                    guestCountField.getText().trim());

            if (guests <= 0) {
                showMessage(
                        "Guest count must be greater than zero.");
                return;
            }

            currentPlan.updatePlan(
                    currentPlan.getWeddingDate(), guests);

            savePlan();

            showMessage(
                    "Guest count updated successfully.");

        } catch (NumberFormatException e) {
            showMessage("Enter a valid guest count.");

        } catch (Exception e) {
            showMessage(
                    "Could not update guests: " + e.getMessage());

            e.printStackTrace();
        }
    }

    @FXML
    public void handleUpdateBudget() {

        if (currentPlan == null) {
            showMessage(
                    "Create or load a wedding plan first.");
            return;
        }

        try {
            double budget = Double.parseDouble(
                    budgetField.getText().trim());

            if (budget <= 0) {
                showMessage(
                        "Budget must be greater than zero.");
                return;
            }

            currentPlan.setBudget(budget);

            savePlan();

            showMessage(
                    "Estimated budget updated successfully.");

        } catch (NumberFormatException e) {
            showMessage("Enter a valid budget.");

        } catch (Exception e) {
            showMessage(
                    "Could not update budget: " + e.getMessage());

            e.printStackTrace();
        }
    }

    @FXML
    public void handleSavePlan() {

        if (currentPlan == null) {
            showMessage(
                    "There is no wedding plan to save.");
            return;
        }

        try {
            savePlan();

            showMessage(
                    "Wedding plan saved successfully.");

        } catch (Exception e) {
            showMessage(
                    "Could not save plan: " + e.getMessage());

            e.printStackTrace();
        }
    }

    private void ensureDataFolder() {

        File folder = new File("data");

        if (!folder.exists()) {
            folder.mkdirs();
        }
    }

    private void savePlan() throws Exception {

        if (currentPlan == null) {
            throw new IllegalStateException(
                    "Wedding plan is missing.");
        }

        ensureDataFolder();

        BinaryFileManager.saveObject(
                PLAN_FILE, currentPlan);

        displayPlanDetails();
    }

    private void displayPlanDetails() {

        if (currentPlan == null) {
            return;
        }

        if (currentPlan.getWeddingDate() != null
                && !currentPlan.getWeddingDate().trim().isEmpty()) {

            weddingDatePicker.setValue(
                    LocalDate.parse(currentPlan.getWeddingDate()));
        }

        guestCountField.setText(
                String.valueOf(currentPlan.getExpectedGuests()));

        budgetField.setText(
                String.valueOf(currentPlan.getEstimatedBudget()));

        planDetailsArea.setText(
                currentPlan.displayPlan());
    }

    // Open Venue Selection
    @FXML
    public void handleOpenVenueSelection() {

        openSelectionScreen(
                "VenueSelectionView.fxml",
                "Select Wedding Venue");
    }

    // Open Catering Selection
    @FXML
    public void handleOpenCateringSelection() {

        openSelectionScreen(
                "CateringSelectionView.fxml",
                "Select Catering Package");
    }

    // Open Decoration Selection
    @FXML
    public void handleOpenDecorationSelection() {

        openSelectionScreen(
                "DecorationSelectionView.fxml",
                "Select Decoration Package");
    }

    // Find FXML from the controller's resource package.
    private URL findFXML(String fileName) {

        URL resource = getClass().getResource(fileName);

        if (resource == null) {
            resource = getClass().getResource("/" + fileName);
        }

        if (resource == null) {
            resource = getClass().getResource(
                    "/com/example/Simulating_operations_of_a_Wedding_planner_and_organizer/Orko/"
                            + fileName);
        }

        return resource;
    }

    private void openSelectionScreen(
            String fileName, String title) {

        if (currentPlan == null) {
            showMessage(
                    "Please create or load a wedding plan first.");
            return;
        }

        try {
            URL resource = findFXML(fileName);

            if (resource == null) {
                showMessage(
                        fileName + " was not found. Check your resources folder.");
                return;
            }

            FXMLLoader loader = new FXMLLoader(resource);
            Parent root = loader.load();

            switch (fileName) {

                case "VenueSelectionView.fxml":

                    VenueSelectionController venueController =
                            loader.getController();

                    venueController.setWeddingPlan(currentPlan);
                    break;

                case "CateringSelectionView.fxml":

                    CateringSelectionController cateringController =
                            loader.getController();

                    cateringController.setWeddingPlan(currentPlan);
                    break;

                case "DecorationSelectionView.fxml":

                    DecorationSelectionController decorationController =
                            loader.getController();

                    decorationController.setWeddingPlan(currentPlan);
                    break;

                default:
                    throw new IllegalArgumentException(
                            "Unknown selection screen: " + fileName);
            }

            Stage stage = new Stage();

            stage.setTitle(title);
            stage.setScene(new Scene(root, 900, 600));

            stage.setOnHidden(event -> {
                try {
                    savePlan();
                    showMessage(
                            title + " screen closed. Wedding plan refreshed.");
                } catch (Exception e) {
                    showMessage(
                            "Could not refresh wedding plan: "
                                    + e.getMessage());
                    e.printStackTrace();
                }
            });

            stage.show();

        } catch (Exception e) {

            showMessage(
                    "Could not open " + title + ": " + e.getMessage());

            e.printStackTrace();
        }
    }

    // Open Booking and Payment
    @FXML
    public void handleOpenBookingsPayments() {

        if (currentPlan == null) {
            showMessage(
                    "Please create or load a wedding plan first.");
            return;
        }

        try {
            URL resource =
                    findFXML("BookingPaymentView.fxml");

            if (resource == null) {
                showMessage(
                        "BookingPaymentView.fxml was not found. Check your resources folder.");
                return;
            }

            FXMLLoader loader = new FXMLLoader(resource);
            Parent root = loader.load();

            BookingPaymentController controller =
                    loader.getController();

            boolean ready =
                    controller.setWeddingPlan(currentPlan);

            if (!ready) {
                return;
            }

            Stage stage = new Stage();

            stage.setTitle("Bookings and Payments");
            stage.setScene(new Scene(root, 950, 650));
            stage.show();

        } catch (Exception e) {

            showMessage(
                    "Could not open bookings: " + e.getMessage());

            e.printStackTrace();
        }
    }

    @FXML
    public void handleLogout() {

        try {
            SessionManager.logout();
            MainApp.showLoginScreen();

        } catch (IOException e) {

            showMessage(
                    "Could not open Login Screen: " + e.getMessage());

            e.printStackTrace();
        }
    }

    private void showMessage(String message) {

        if (messageLabel != null) {
            messageLabel.setText(message);
        }
    }
}
