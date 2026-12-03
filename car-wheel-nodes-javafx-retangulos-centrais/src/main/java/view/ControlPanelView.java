package view;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import model.Car;
import model.VehicleType;

public final class ControlPanelView extends VBox {
    private final TextField modelField = new TextField();
    private final TextField brandField = new TextField();
    private final ComboBox<VehicleType> typeBox = new ComboBox<>();
    private final Label registrationLabel = new Label("Gerada ao adicionar");
    private final Label statusLabel = new Label("Sistema pronto.");
    private final Button registerButton = new Button("Adicionar veículo");
    private final Button updateButton = new Button("Alterar selecionado");
    private final Button removeButton = new Button("Remover selecionado");
    private final Button rotateButton = new Button("Rodar agora");
    private final Button animationButton = new Button("Pausar animação");
    private final ListView<Car> vehicleList = new ListView<>();

    public ControlPanelView() {
        setSpacing(10);
        setPadding(new Insets(22));
        getStyleClass().add("control-panel");

        Label title = new Label("Gestão de veículos");
        title.getStyleClass().add("panel-title");
        modelField.setPromptText("Modelo (ex.: Civic)");
        brandField.setPromptText("Marca (ex.: Honda)");
        typeBox.getItems().setAll(VehicleType.values());
        typeBox.setValue(VehicleType.CARRO);

        GridPane form = new GridPane();
        form.setHgap(9);
        form.setVgap(9);
        form.add(new Label("Modelo"), 0, 0);
        form.add(modelField, 1, 0);
        form.add(new Label("Marca"), 0, 1);
        form.add(brandField, 1, 1);
        form.add(new Label("Tipo"), 0, 2);
        form.add(typeBox, 1, 2);
        form.add(new Label("Matrícula"), 0, 3);
        form.add(registrationLabel, 1, 3);

        registerButton.getStyleClass().add("primary-button");
        updateButton.getStyleClass().add("secondary-button");
        removeButton.getStyleClass().add("danger-button");
        rotateButton.getStyleClass().add("secondary-button");
        animationButton.getStyleClass().add("secondary-button");

        vehicleList.setPrefHeight(175);
        vehicleList.setCellFactory(list -> new ListCell<>() {
            @Override
            protected void updateItem(Car item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.shortDescription());
                getStyleClass().remove("vehicle-card");
                if (!empty) getStyleClass().add("vehicle-card");
            }
        });

        getChildren().addAll(title, form, registerButton, updateButton, removeButton,
                statusLabel, new Label("Veículos registados"), vehicleList,
                new Label("Movimento"), rotateButton, animationButton);
    }

    public TextField getModelField() { return modelField; }
    public TextField getBrandField() { return brandField; }
    public ComboBox<VehicleType> getTypeBox() { return typeBox; }
    public Label getRegistrationLabel() { return registrationLabel; }
    public Label getStatusLabel() { return statusLabel; }
    public Button getRegisterButton() { return registerButton; }
    public Button getUpdateButton() { return updateButton; }
    public Button getRemoveButton() { return removeButton; }
    public Button getRotateButton() { return rotateButton; }
    public Button getAnimationButton() { return animationButton; }
    public ListView<Car> getVehicleList() { return vehicleList; }
}
