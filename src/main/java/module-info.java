module csc213.weddingplanner {
    requires javafx.controls;
    requires javafx.fxml;

    opens csc213.weddingplanner to javafx.fxml;
    opens csc213.weddingplanner.nonuser to javafx.base;
    opens csc213.weddingplanner.user to javafx.base;
    opens csc213.weddingplanner.utility to javafx.base;

    exports csc213.weddingplanner;
    exports csc213.weddingplanner.nonuser;
    exports csc213.weddingplanner.user;
    exports csc213.weddingplanner.utility;
}
