module com.example.final_project_draft {

    requires javafx.controls;
    requires javafx.fxml;

    exports com.example.final_project_draft;

    opens com.example.final_project_draft to javafx.fxml;
}
