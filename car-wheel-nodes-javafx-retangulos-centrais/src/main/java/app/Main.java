package app;

import controller.MainController;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import model.WheelSystem;
import view.MainView;

public final class Main extends Application {
    @Override
    public void start(Stage stage) {
        WheelSystem system = new WheelSystem();
        MainView view = new MainView();
        MainController controller = new MainController(system, view);
        controller.start();

        Scene scene = new Scene(view, 1180, 760);
        scene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());
        stage.setTitle("Circuito dos Nodes — JavaFX MVC");
        stage.setMinWidth(980);
        stage.setMinHeight(680);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
