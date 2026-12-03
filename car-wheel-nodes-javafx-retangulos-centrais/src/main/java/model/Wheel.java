package model;

import repository.LinkedNodeCircuit;

public final class Wheel {
    private final String name;
    private final int topIndex;
    private final int rightIndex;
    private final int bottomIndex;
    private final int leftIndex;

    public Wheel(String name, int topIndex, int rightIndex, int bottomIndex, int leftIndex) {
        this.name = name;
        this.topIndex = topIndex;
        this.rightIndex = rightIndex;
        this.bottomIndex = bottomIndex;
        this.leftIndex = leftIndex;
    }

    public String getName() { return name; }
    public Node getTop(LinkedNodeCircuit circuit) { return circuit.getNodeAt(topIndex); }
    public Node getRight(LinkedNodeCircuit circuit) { return circuit.getNodeAt(rightIndex); }
    public Node getBottom(LinkedNodeCircuit circuit) { return circuit.getNodeAt(bottomIndex); }
    public Node getLeft(LinkedNodeCircuit circuit) { return circuit.getNodeAt(leftIndex); }
}
