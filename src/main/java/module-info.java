module com.example.weddingplanner {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.weddingplanner to javafx.fxml;
    exports com.example.weddingplanner;
}