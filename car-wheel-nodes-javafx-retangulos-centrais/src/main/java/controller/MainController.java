package controller;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;
import model.Car;
import model.WheelSystem;
import view.ControlPanelView;
import view.MainView;

public final class MainController {
    private final WheelSystem system;
    private final MainView view;
    private Timeline timeline;

    public MainController(WheelSystem system, MainView view) {
        this.system = system;
        this.view = view;
    }

    public void start() {
        ControlPanelView panel = view.getControlPanel();
        panel.getRegisterButton().setOnAction(event -> addVehicle());
        panel.getUpdateButton().setOnAction(event -> updateSelectedVehicle());
        panel.getRemoveButton().setOnAction(event -> removeSelectedVehicle());
        panel.getRotateButton().setOnAction(event -> rotate());
        panel.getAnimationButton().setOnAction(event -> toggleAnimation());
        panel.getVehicleList().getSelectionModel().selectedItemProperty()
                .addListener((observable, oldCar, selectedCar) -> loadVehicle(selectedCar));
        refreshVehicleList();
        refresh();
        timeline = new Timeline(new KeyFrame(Duration.millis(1100), event -> rotate()));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }

    private void addVehicle() {
        ControlPanelView panel = view.getControlPanel();
        try {
            Car car = new Car(panel.getModelField().getText(), panel.getBrandField().getText(), panel.getTypeBox().getValue());
            if (!system.placeVehicle(car)) {
                panel.getStatusLabel().setText("Não existem Nodes livres.");
                return;
            }
            panel.getRegistrationLabel().setText(car.getRegistration());
            panel.getStatusLabel().setText("Veículo adicionado com sucesso.");
            clearForm();
            refreshVehicleList();
            refresh();
        } catch (IllegalArgumentException exception) {
            panel.getStatusLabel().setText(exception.getMessage());
        }
    }

    private void updateSelectedVehicle() {
        ControlPanelView panel = view.getControlPanel();
        Car selected = panel.getVehicleList().getSelectionModel().getSelectedItem();
        if (selected == null) {
            panel.getStatusLabel().setText("Seleciona primeiro um veículo.");
            return;
        }
        try {
            Car updated = selected.edited(panel.getModelField().getText(), panel.getBrandField().getText(), panel.getTypeBox().getValue());
            system.updateVehicle(selected, updated);
            panel.getRegistrationLabel().setText(updated.getRegistration());
            panel.getStatusLabel().setText("Veículo alterado. A matrícula foi mantida.");
            refreshVehicleList();
            refresh();
        } catch (IllegalArgumentException exception) {
            panel.getStatusLabel().setText(exception.getMessage());
        }
    }

    private void removeSelectedVehicle() {
        ControlPanelView panel = view.getControlPanel();
        Car selected = panel.getVehicleList().getSelectionModel().getSelectedItem();
        if (selected == null) {
            panel.getStatusLabel().setText("Seleciona primeiro um veículo.");
            return;
        }
        system.removeVehicle(selected);
        clearForm();
        panel.getStatusLabel().setText("Veículo removido. O Node voltou ao seu nome original.");
        refreshVehicleList();
        refresh();
    }

    private void loadVehicle(Car car) {
        if (car == null) return;
        ControlPanelView panel = view.getControlPanel();
        panel.getModelField().setText(car.getModel());
        panel.getBrandField().setText(car.getBrand());
        panel.getTypeBox().setValue(car.getType());
        panel.getRegistrationLabel().setText(car.getRegistration());
        panel.getStatusLabel().setText("Veículo selecionado para edição.");
    }

    private void clearForm() {
        ControlPanelView panel = view.getControlPanel();
        panel.getModelField().clear();
        panel.getBrandField().clear();
        panel.getTypeBox().setValue(model.VehicleType.CARRO);
        panel.getRegistrationLabel().setText("Gerada ao adicionar");
        panel.getVehicleList().getSelectionModel().clearSelection();
    }

    private void refreshVehicleList() {
        view.getControlPanel().getVehicleList().getItems().setAll(system.getVehicles());
    }

    private void rotate() {
        system.rotateOnce();
        refreshVehicleList();
        refresh();
    }

    private void toggleAnimation() {
        ControlPanelView panel = view.getControlPanel();
        if (timeline.getStatus() == Timeline.Status.RUNNING) {
            timeline.pause();
            panel.getAnimationButton().setText("Continuar animação");
        } else {
            timeline.play();
            panel.getAnimationButton().setText("Pausar animação");
        }
    }

    private void refresh() {
        view.getCircuitView().refresh(system.getCircuit(), system.getWheel1(), system.getWheel2(), system.getWheel3());
    }
}
