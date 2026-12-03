package model;

public final class Node {
    private final String id;
    private Car car;

    public Node(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("O identificador do Node é obrigatório.");
        }
        this.id = id;
    }

    public String getId() { return id; }
    public Car getCar() { return car; }
    public void placeCar(Car car) { this.car = car; }
    public boolean isOccupied() { return car != null; }
}
