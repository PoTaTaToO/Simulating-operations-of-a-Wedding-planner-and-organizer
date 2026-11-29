
module com.example.Simulating_operations_of_a_Wedding_planner_and_organizer {

    requires javafx.controls;
    requires javafx.fxml;

    // Open main package for JavaFX FXML
    opens com.example.Simulating_operations_of_a_Wedding_planner_and_organizer
            to javafx.fxml;

    // Export main package
    exports com.example.Simulating_operations_of_a_Wedding_planner_and_organizer;

    // Allow JavaFX to access MainApp
    exports com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko
            to javafx.graphics;

    // Allow FXML to access classes in Orko
    opens com.example.Simulating_operations_of_a_Wedding_planner_and_organizer.Orko
            to javafx.fxml;
}
