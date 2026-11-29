package csc213.weddingplanner;

import csc213.weddingplanner.nonuser.*;
import csc213.weddingplanner.utility.*;
import csc213.weddingplanner.nonuser.DecorBooking;
import csc213.weddingplanner.nonuser.DecorInventoryItem;
import csc213.weddingplanner.nonuser.DecorPackage;
import csc213.weddingplanner.utility.BinaryFileHelper;
import csc213.weddingplanner.utility.InputValidator;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;
import java.util.UUID;

public class DecoratorDashboardController {

    @FXML private TextField pkgNameField;
    @FXML private TextField pkgDescField;
    @FXML private TextField pkgPriceField;
    @FXML private TextField pkgItemsField;
    @FXML private ListView<DecorPackage> decorPackageListView;

    @FXML private ComboBox<DecorBooking> decorBookingComboBox;
    @FXML private Label reviewSummaryLabel;
    @FXML private TextField reviewReplyField;

    @FXML private TextField customDecorAddOnField;
    @FXML private TextField invoiceExtraField;
    @FXML private TextField invoiceDiscountField;

    @FXML private ComboBox<DecorInventoryItem> inventoryItemComboBox;
    @FXML private TextField inventoryQtyField;
    @FXML private TextField setupCrewField;
    @FXML private ComboBox<String> setupStageComboBox;
    @FXML private TextField setupPhotoField;

    private BinaryFileHelper.WeddingDatabase db;

    @FXML
    public void initialize() {
        db = BinaryFileHelper.readFromBinaryFile();
        setupStageComboBox.setItems(FXCollections.observableArrayList(
                "Not Started", "Stage Complete", "Lighting Complete", "Final Touch"
        ));
        decorBookingComboBox.setOnAction(event -> {
            DecorBooking selected = decorBookingComboBox.getValue();
            if (selected != null) {
                String reply = selected.getDecoratorReply() == null ? "None" : selected.getDecoratorReply();
                reviewSummaryLabel.setText("Review: " + selected.getClientReview() + " | Reply: " + reply);
            }
        });
        refreshControls();
    }

    @FXML
    private void onCreatePackage() {
        if (!InputValidator.hasText(pkgNameField.getText()) ||
                !InputValidator.hasText(pkgDescField.getText()) ||
                !InputValidator.hasText(pkgItemsField.getText())) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "All package text fields are required.");
            return;
        }
        if (!InputValidator.isPositiveDouble(pkgPriceField.getText())) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Base price must be greater than 0.");
            return;
        }

        DecorPackage pkg = new DecorPackage(
                "DP-" + UUID.randomUUID().toString().substring(0, 4),
                pkgNameField.getText().trim(),
                pkgDescField.getText().trim(),
                Double.parseDouble(pkgPriceField.getText().trim()),
                pkgItemsField.getText().trim()
        );
        db.decorPackages.add(pkg);
        persistAndNotify("Goal 1: Created decoration theme package.");
        pkgNameField.clear();
        pkgDescField.clear();
        pkgPriceField.clear();
        pkgItemsField.clear();
    }

    @FXML
    private void onAcceptBooking() {
        DecorBooking booking = decorBookingComboBox.getValue();
        if (booking == null) {
            showAlert(Alert.AlertType.WARNING, "Selection Required", "Select a booking first.");
            return;
        }
        booking.setStatus("Accepted");
        persistAndNotify("Goal 2: Booking accepted.");
    }

    @FXML
    private void onDeclineBooking() {
        DecorBooking booking = decorBookingComboBox.getValue();
        if (booking == null) {
            showAlert(Alert.AlertType.WARNING, "Selection Required", "Select a booking first.");
            return;
        }
        booking.setStatus("Declined");
        persistAndNotify("Goal 2: Booking declined.");
    }

    @FXML
    private void onSaveCustomPlan() {
        DecorBooking booking = decorBookingComboBox.getValue();
        if (booking == null) {
            showAlert(Alert.AlertType.WARNING, "Selection Required", "Select a booking in G2 & G8 tab first.");
            return;
        }
        if (!InputValidator.isNonNegativeDouble(customDecorAddOnField.getText())) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Add-on cost must be 0 or more.");
            return;
        }
        double total = booking.getBaseCost() + Double.parseDouble(customDecorAddOnField.getText().trim());
        booking.setCustomPlanCost(total);
        persistAndNotify("Goal 3: Custom plan total saved: $" + total);
        customDecorAddOnField.clear();
    }

    @FXML
    private void onUpdateStock() {
        DecorInventoryItem item = inventoryItemComboBox.getValue();
        if (item == null) {
            showAlert(Alert.AlertType.WARNING, "Selection Required", "Select an inventory item.");
            return;
        }
        if (!InputValidator.isNonNegativeInt(inventoryQtyField.getText())) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Quantity must be 0 or a positive integer.");
            return;
        }
        int qty = Integer.parseInt(inventoryQtyField.getText().trim());
        item.setQuantity(qty);
        String warning = qty < 5 ? " (Low stock alert: below 5)" : "";
        persistAndNotify("Goal 4: Updated stock to " + qty + warning);
        inventoryQtyField.clear();
    }

    @FXML
    private void onAssignSetupCrew() {
        DecorBooking booking = decorBookingComboBox.getValue();
        if (booking == null || !InputValidator.hasText(setupCrewField.getText())) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Select a booking and enter crew details.");
            return;
        }
        booking.setSetupCrew(setupCrewField.getText().trim());
        persistAndNotify("Goal 5: Assigned setup crew.");
        setupCrewField.clear();
    }

    @FXML
    private void onUpdateSetupProgress() {
        DecorBooking booking = decorBookingComboBox.getValue();
        String stage = setupStageComboBox.getValue();
        if (booking == null || !InputValidator.hasText(stage)) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Select a booking and a setup stage.");
            return;
        }
        booking.setSetupStage(stage);
        if (InputValidator.hasText(setupPhotoField.getText())) {
            booking.setSetupPhotoPath(setupPhotoField.getText().trim());
        }
        persistAndNotify("Goal 6: Setup progress updated to " + stage + ".");
        setupPhotoField.clear();
    }

    @FXML
    private void onGenerateInvoice() {
        DecorBooking booking = decorBookingComboBox.getValue();
        if (booking == null) {
            showAlert(Alert.AlertType.WARNING, "Selection Required", "Select a booking first.");
            return;
        }
        if (!InputValidator.isNonNegativeDouble(invoiceExtraField.getText()) ||
                !InputValidator.isNonNegativeDouble(invoiceDiscountField.getText())) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Enter valid non-negative numbers.");
            return;
        }
        double extra = Double.parseDouble(invoiceExtraField.getText().trim());
        double discount = Double.parseDouble(invoiceDiscountField.getText().trim());
        if (!InputValidator.isValidDiscountPercent(discount)) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Discount must be between 0% and 50%.");
            return;
        }
        double subtotal = booking.getCustomPlanCost() + extra;
        double net = subtotal - (subtotal * (discount / 100.0));
        booking.setFinalInvoiceTotal(net);
        persistAndNotify("Goal 7: Final invoice total: $" + String.format("%.2f", net));
        invoiceExtraField.clear();
        invoiceDiscountField.clear();
    }

    @FXML
    private void onPostReply() {
        DecorBooking booking = decorBookingComboBox.getValue();
        if (booking == null || !InputValidator.hasText(reviewReplyField.getText())) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Select a booking and enter a reply.");
            return;
        }
        booking.setDecoratorReply(reviewReplyField.getText().trim());
        persistAndNotify("Goal 8: Reply posted to client review.");
        reviewReplyField.clear();
    }

    private void persistAndNotify(String msg) {
        try {
            BinaryFileHelper.writeToBinaryFile(db);
            refreshControls();
            showAlert(Alert.AlertType.INFORMATION, "Saved to Binary File", msg);
        } catch (IOException ex) {
            showAlert(Alert.AlertType.ERROR, "Binary File Error", ex.getMessage());
        }
    }

    private void refreshControls() {
        decorPackageListView.setItems(FXCollections.observableArrayList(db.decorPackages));
        decorBookingComboBox.setItems(FXCollections.observableArrayList(db.decorBookings));
        inventoryItemComboBox.setItems(FXCollections.observableArrayList(db.decorInventory));
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
