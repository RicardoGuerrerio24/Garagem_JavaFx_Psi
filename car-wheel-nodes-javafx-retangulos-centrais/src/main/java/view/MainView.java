package view;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;

public final class MainView extends BorderPane {
    private final ControlPanelView controlPanel = new ControlPanelView();
    private final CircuitView circuitView = new CircuitView();
    private final Label header = new Label("Circuito dos Nodes — JavaFX / MVC");

    public MainView() {
        getStyleClass().add("root-view");
        header.getStyleClass().add("header");
        BorderPane.setMargin(header, new Insets(18, 24, 10, 24));
        setTop(header);
        setLeft(controlPanel);
        setCenter(circuitView);
    }

    public ControlPanelView getControlPanel() { return controlPanel; }
    public CircuitView getCircuitView() { return circuitView; }
}
