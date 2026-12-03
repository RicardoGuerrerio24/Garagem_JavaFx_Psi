package view;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import model.Node;
import model.Wheel;
import repository.LinkedNodeCircuit;

/** Agrega três WheelGraphic e os rótulos dos Nodes numa única cena visual. */
public final class CircuitView extends Pane {
    private final WheelGraphic wheel1 = new WheelGraphic("BOLA 1");
    private final WheelGraphic wheel2 = new WheelGraphic("BOLA 2");
    private final WheelGraphic wheel3 = new WheelGraphic("BOLA 3");

    public CircuitView() {
        getStyleClass().add("circuit-panel");
        getChildren().addAll(wheel1, wheel2, wheel3);
        setPrefSize(820, 560);
    }

    public void refresh(LinkedNodeCircuit circuit, Wheel w1, Wheel w2, Wheel w3) {
        getChildren().removeIf(node -> node.getUserData() instanceof Label);
        positionWheel(wheel1, 30, 145);
        positionWheel(wheel2, 270, 145);
        positionWheel(wheel3, 510, 145);

        addLabel(label(w1.getTop(circuit)), 155, 155);
        addLabel(label(w1.getBottom(circuit)), 155, 380);
        addLabel(label(w1.getLeft(circuit)), 42, 255);
        addLabel(label(w2.getTop(circuit)), 395, 155);
        addLabel(label(w2.getBottom(circuit)), 395, 380);
        addLabel(label(w3.getTop(circuit)), 635, 155);
        addLabel(label(w3.getRight(circuit)), 748, 255);
        addLabel(label(w3.getBottom(circuit)), 635, 380);

        addLabel(combine(circuit.getNodeAt(1), circuit.getNodeAt(9)), 275, 255);
        addLabel(combine(circuit.getNodeAt(3), circuit.getNodeAt(7)), 515, 255);
    }

    private void positionWheel(WheelGraphic wheel, double x, double y) {
        wheel.relocate(x, y);
    }

    private void addLabel(String text, double x, double y) {
        Label label = new Label(text);
        label.setUserData(label);
        label.setAlignment(Pos.CENTER);
        boolean connection = text.contains(" & ");
        label.setMinWidth(connection ? 220 : 86);
        label.setPrefWidth(connection ? 220 : 86);
        label.setMaxWidth(connection ? 220 : 120);
        label.setWrapText(false);
        label.setLayoutX(x - (connection ? 110 : 43));
        label.setLayoutY(y - 16);
        label.getStyleClass().add(connection ? "connection-label" : "node-label");
        getChildren().add(label);
    }

    private String combine(Node first, Node second) {
        String left = label(first);
        String right = label(second);
        if (left.isEmpty()) return right;
        if (right.isEmpty()) return left;
        return left + " & " + right;
    }

    private String label(Node node) {
        if (node == null) return "";
        if (node.getCar() != null) return node.getCar().getRegistration();
        return node.getId();
    }
}
