
package com.example.final_project_draft;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableView;

import com.example.final_project_draft.Util.BinaryFileManager;

public class CateringDataController {

    private static final String FILE_NAME = "cateringData.dat";

    @FXML
    private TableView<CateringBooking> cateringTable;

    private final ObservableList<CateringBooking> cateringList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        if (cateringTable != null) {
            cateringTable.setItems(cateringList);
        }

        loadCateringData();
    }

    @FXML
    public void loadCateringData() {
        cateringList.clear();

        cateringList.addAll(
                BinaryFileManager.<CateringBooking>loadList(FILE_NAME)
        );
    }

    @FXML
    public void saveCateringData() {
        BinaryFileManager.saveList(FILE_NAME, cateringList);

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setContentText("Catering data saved successfully.");
        alert.showAndWait();
    }
}
