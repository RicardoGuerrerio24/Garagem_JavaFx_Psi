package model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import repository.LinkedNodeCircuit;

/** Agrega o circuito, as rodas e as operações do domínio. */
public final class WheelSystem {
    private final LinkedNodeCircuit circuit = new LinkedNodeCircuit();
    private final Wheel wheel1 = new Wheel("Bola 1", 0, 1, 10, 11);
    private final Wheel wheel2 = new Wheel("Bola 2", 8, 3, 2, 9);
    private final Wheel wheel3 = new Wheel("Bola 3", 4, 5, 6, 7);

    public WheelSystem() {
        Node node1 = new Node("1");
        Node node2 = new Node("2");
        Node nodeC = new Node("C");
        Node nodeA1 = new Node("A1");
        Node nodeA2 = new Node("A2");
        Node nodeA3 = new Node("A3");
        Node nodeA4 = new Node("A4");
        Node nodeA5 = new Node("A5");
        Node nodeB = new Node("B");
        Node nodeD = new Node("D");
        Node node3 = new Node("3");
        Node node4 = new Node("4");

        // A ordem da corrente permanece exatamente igual.
        circuit.add("1", node1);
        circuit.add("2-left", node2);
        circuit.add("C", nodeC);
        circuit.add("A1-left", nodeA1);
        circuit.add("A2", nodeA2);
        circuit.add("A3", nodeA3);
        circuit.add("A4", nodeA4);
        circuit.add("A1-right", nodeA5);
        circuit.add("B", nodeB);
        circuit.add("2-right", nodeD);
        circuit.add("3", node3);
        circuit.add("4", node4);

        node3.placeCar(new Car("Veículo 1", "Modelo 1", VehicleType.CARRO));
        nodeB.placeCar(new Car("Veículo 2", "Modelo 2", VehicleType.MOTA));
        node1.placeCar(new Car("Veículo 3", "Modelo 3", VehicleType.BARCO));
        nodeA2.placeCar(new Car("Veículo 4", "Modelo 4", VehicleType.CARRO));
        nodeC.placeCar(new Car("Veículo 5", "Modelo 5", VehicleType.MOTA));
    }

    public void rotateOnce() { circuit.rotateSimultaneously(); }

    public boolean placeVehicle(Car car) {
        for (Node node : uniqueNodes()) {
            if (!node.isOccupied()) {
                node.placeCar(car);
                return true;
            }
        }
        return false;
    }

    public boolean removeVehicle(Car car) {
        Node node = findNodeContaining(car);
        if (node == null) return false;
        node.placeCar(null);
        return true;
    }

    public boolean updateVehicle(Car oldCar, Car updatedCar) {
        Node node = findNodeContaining(oldCar);
        if (node == null) return false;
        node.placeCar(updatedCar);
        return true;
    }

    public Node findNodeContaining(Car car) {
        for (Node node : uniqueNodes()) {
            if (node.getCar() == car) return node;
        }
        return null;
    }

    public List<Node> uniqueNodes() {
        Set<Node> visited = new LinkedHashSet<>();
        for (int i = 0; i < circuit.size(); i++) {
            Node node = circuit.getNodeAt(i);
            if (node != null) visited.add(node);
        }
        return new ArrayList<>(visited);
    }

    public List<Car> getVehicles() {
        Set<Car> vehicles = new LinkedHashSet<>();
        for (Node node : uniqueNodes()) {
            if (node.getCar() != null) vehicles.add(node.getCar());
        }
        return new ArrayList<>(vehicles);
    }

    public LinkedNodeCircuit getCircuit() { return circuit; }
    public Wheel getWheel1() { return wheel1; }
    public Wheel getWheel2() { return wheel2; }
    public Wheel getWheel3() { return wheel3; }
}
