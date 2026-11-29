package csc213.weddingplanner;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.stage.Stage;

public class WeddingPlannerApplication extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        TabPane tabs = new TabPane();
        tabs.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);

        Tab decoratorTab = new Tab("User-5: Decorator");
        decoratorTab.setContent(FXMLLoader.load(
                getClass().getResource("/csc213/weddingplanner/DecoratorDashboardView.fxml")
        ));

        Tab photographerTab = new Tab("User-6: Photographer / Videographer");
        photographerTab.setContent(FXMLLoader.load(
                getClass().getResource("/csc213/weddingplanner/PhotographerDashboardView.fxml")
        ));

        tabs.getTabs().addAll(decoratorTab, photographerTab);
        stage.setScene(new Scene(tabs, 790, 575));
        stage.setTitle("CSC213 Wedding Planner - User 5 & User 6");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
