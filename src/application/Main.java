package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TabPane;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("FX Mini Studio");
        primaryStage.setMinWidth(800);
        primaryStage.setMinHeight(600);

        BorderPane root = new BorderPane();

        // Menu
        MenuBar menuBar = new MenuBar();
        Menu helpMenu = new Menu("Help");
        MenuItem aboutItem = new MenuItem("About");
        aboutItem.setOnAction(e -> {
            // Simple About dialog
            javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
            alert.setTitle("About FX Mini Studio");
            alert.setHeaderText("FX Mini Studio");
            alert.setContentText("Demonstrates JavaFX layouts, graphics, bindings, and custom components.");
            alert.showAndWait();
        });
        helpMenu.getItems().add(aboutItem);
        menuBar.getMenus().add(helpMenu);
        root.setTop(menuBar);

        // Tabs
        TabPane tabPane = new TabPane();
        tabPane.getTabs().addAll(
                LayoutTab.createTab(),
                GraphicsTab.createTab(),
                ClockTab.createTab()
        );

        root.setCenter(tabPane);

        Scene scene = new Scene(root, 900, 700);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
