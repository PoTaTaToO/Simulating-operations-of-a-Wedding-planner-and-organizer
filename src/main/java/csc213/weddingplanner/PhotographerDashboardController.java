package csc213.weddingplanner;

import csc213.weddingplanner.nonuser.*;
import csc213.weddingplanner.utility.*;
import csc213.weddingplanner.nonuser.MediaEquipment;
import csc213.weddingplanner.nonuser.MediaPackage;
import csc213.weddingplanner.nonuser.ShootBooking;
import csc213.weddingplanner.utility.BinaryFileHelper;
import csc213.weddingplanner.utility.InputValidator;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;
import java.time.LocalDate;
import java.util.UUID;

public class PhotographerDashboardController {

    @FXML private TextField mediaTitleField;
    @FXML private TextField mediaHoursField;
    @FXML private TextField mediaShootersField;
    @FXML private TextField mediaDeliverablesField;
    @FXML private TextField mediaPriceField;
    @FXML private ListView<MediaPackage> mediaPackageListView;
    @FXML private DatePicker blockDatePicker;

    @FXML private ComboBox<ShootBooking> shootBookingComboBox;
    @FXML private ComboBox<MediaEquipment> equipmentComboBox;
    @FXML private TextField shootCrewField;

    @FXML private TextField previewLinkField;
    @FXML private TextField galleryPinField;
    @FXML private ComboBox<String> editingStageComboBox;
    @FXML private TextField shootExpensesField;

    private BinaryFileHelper.WeddingDatabase db;

    @FXML
    public void initialize() {
        db = BinaryFileHelper.readFromBinaryFile();
        editingStageComboBox.setItems(FXCollections.observableArrayList(
                "Backup", "Selection", "Color Grading", "Video Cut", "Final Export"
        ));
        refreshControls();
    }

    @FXML
    private void onCreateMediaPackage() {
        if (!InputValidator.hasText(mediaTitleField.getText()) ||
                !InputValidator.hasText(mediaDeliverablesField.getText())) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Title and deliverables are required.");
            return;
        }
        if (!InputValidator.isPositiveInt(mediaHoursField.getText()) ||
                !InputValidator.isPositiveInt(mediaShootersField.getText()) ||
                !InputValidator.isPositiveDouble(mediaPriceField.getText())) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Hours, shooters, and price must be positive.");
            return;
        }

        MediaPackage pkg = new MediaPackage(
                "MP-" + UUID.randomUUID().toString().substring(0, 4),
                mediaTitleField.getText().trim(),
                Integer.parseInt(mediaHoursField.getText().trim()),
                Integer.parseInt(mediaShootersField.getText().trim()),
                mediaDeliverablesField.getText().trim(),
                Double.parseDouble(mediaPriceField.getText().trim())
        );
        db.mediaPackages.add(pkg);
        persistAndNotify("Goal 1: Created photography/videography package.");
        mediaTitleField.clear();
        mediaHoursField.clear();
        mediaShootersField.clear();
        mediaDeliverablesField.clear();
        mediaPriceField.clear();
    }

    @FXML
    private void onBlockDate() {
        LocalDate date = blockDatePicker.getValue();
        if (!InputValidator.isValidDate(date)) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Please select a valid date.");
            return;
        }
        if (!db.blockedDates.contains(date)) {
            db.blockedDates.add(date);
        }
        persistAndNotify("Goal 2: Blocked date " + date + ".");
    }

    @FXML
    private void onAcceptShoot() {
        ShootBooking shoot = shootBookingComboBox.getValue();
        if (shoot == null) {
            showAlert(Alert.AlertType.WARNING, "Selection Required", "Select a shoot booking first.");
            return;
        }
        shoot.setStatus("Confirmed");
        persistAndNotify("Goal 3: Shoot booking confirmed.");
    }

    @FXML
    private void onDeclineShoot() {
        ShootBooking shoot = shootBookingComboBox.getValue();
        if (shoot == null) {
            showAlert(Alert.AlertType.WARNING, "Selection Required", "Select a shoot booking first.");
            return;
        }
        shoot.setStatus("Declined");
        persistAndNotify("Goal 3: Shoot booking declined.");
    }

    @FXML
    private void onAssignGearAndCrew() {
        ShootBooking shoot = shootBookingComboBox.getValue();
        MediaEquipment gear = equipmentComboBox.getValue();
        if (shoot == null || gear == null || !InputValidator.hasText(shootCrewField.getText())) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Select a shoot, equipment, and enter crew names.");
            return;
        }
        gear.setAvailable(false);
        shoot.setCrewAndGear(shootCrewField.getText().trim() + " | " + gear.getModel());
        persistAndNotify("Goal 4: Assigned gear and crew.");
        shootCrewField.clear();
    }

    @FXML
    private void onUploadPreviewLink() {
        ShootBooking shoot = shootBookingComboBox.getValue();
        if (shoot == null) {
            showAlert(Alert.AlertType.WARNING, "Selection Required", "Select a shoot booking first.");
            return;
        }
        if (!InputValidator.isValidUrl(previewLinkField.getText()) || !InputValidator.hasText(galleryPinField.getText())) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Enter a valid http/https URL and access PIN.");
            return;
        }
        shoot.setPreviewLink(previewLinkField.getText().trim());
        shoot.setGalleryPin(galleryPinField.getText().trim());
        persistAndNotify("Goal 5: Preview link and PIN saved.");
        previewLinkField.clear();
        galleryPinField.clear();
    }

    @FXML
    private void onUpdateEditingStage() {
        ShootBooking shoot = shootBookingComboBox.getValue();
        String stage = editingStageComboBox.getValue();
        if (shoot == null || !InputValidator.hasText(stage)) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Select a shoot and editing stage.");
            return;
        }
        int pct = switch (stage) {
            case "Backup" -> 20;
            case "Selection" -> 40;
            case "Color Grading" -> 65;
            case "Video Cut" -> 85;
            case "Final Export" -> 100;
            default -> 0;
        };
        shoot.setEditingStage(stage);
        shoot.setProgressPercent(pct);
        persistAndNotify("Goal 6: Editing stage updated to " + stage + " (" + pct + "%).");
    }

    @FXML
    private void onCalculateNetProfit() {
        ShootBooking shoot = shootBookingComboBox.getValue();
        if (shoot == null) {
            showAlert(Alert.AlertType.WARNING, "Selection Required", "Select a shoot booking first.");
            return;
        }
        if (!InputValidator.isNonNegativeDouble(shootExpensesField.getText())) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Expenses must be 0 or more.");
            return;
        }
        double expenses = Double.parseDouble(shootExpensesField.getText().trim());
        double profit = shoot.getPackageFee() - expenses;
        shoot.setTotalExpenses(expenses);
        shoot.setNetProfit(profit);
        persistAndNotify("Goal 7: Net profit = $" + String.format("%.2f", profit));
        shootExpensesField.clear();
    }

    @FXML
    private void onRequestFeedback() {
        ShootBooking shoot = shootBookingComboBox.getValue();
        if (shoot == null) {
            showAlert(Alert.AlertType.WARNING, "Selection Required", "Select a shoot booking first.");
            return;
        }
        shoot.setReviewRequested(true);
        persistAndNotify("Goal 8: Feedback request sent to client.");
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
        mediaPackageListView.setItems(FXCollections.observableArrayList(db.mediaPackages));
        shootBookingComboBox.setItems(FXCollections.observableArrayList(db.shootBookings));
        equipmentComboBox.setItems(FXCollections.observableArrayList(db.mediaEquipment));
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
