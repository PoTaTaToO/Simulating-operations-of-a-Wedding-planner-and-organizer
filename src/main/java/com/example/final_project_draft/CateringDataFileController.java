
package com.example.final_project_draft;

import com.example.final_project_draft.Util.BinaryFileManager;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableView;

public class CateringDataFileController {

    private static final String FILE_NAME = "cateringDataFile.dat";

    @FXML
    private TableView<CateringBooking> cateringTable;

    private final ObservableList<CateringBooking> bookingList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        if (cateringTable != null) {
            cateringTable.setItems(bookingList);
        }

        loadData();
    }

    @FXML
    public void loadData() {
        CateringDataFile data =
                (CateringDataFile) BinaryFileManager.loadData(FILE_NAME);

        bookingList.clear();

        if (data != null && data.getCateringBookings() != null) {
            bookingList.addAll(data.getCateringBookings());
        }
    }

    @FXML
    public void saveData() {
        CateringDataFile data = new CateringDataFile(bookingList);

        BinaryFileManager.saveData(FILE_NAME, data);

        showAlert(
                "Catering data saved successfully.",
                Alert.AlertType.INFORMATION
        );
    }

    private void showAlert(String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}

