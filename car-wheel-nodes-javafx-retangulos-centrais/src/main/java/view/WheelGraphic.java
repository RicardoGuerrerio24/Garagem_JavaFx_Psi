package view;

import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Text;

/** Componente visual reutilizável que representa uma roda. */
public final class WheelGraphic extends StackPane {
    public WheelGraphic(String title) {
        setPrefSize(250, 250);
        Circle circle = new Circle(118);
        circle.setFill(Color.TRANSPARENT);
        circle.setStroke(Color.web("#8da2bd"));
        circle.setStrokeWidth(3);
        Text titleText = new Text(title);
        titleText.getStyleClass().add("wheel-title");
        getChildren().addAll(circle, titleText);
        setMouseTransparent(true);
    }
}
