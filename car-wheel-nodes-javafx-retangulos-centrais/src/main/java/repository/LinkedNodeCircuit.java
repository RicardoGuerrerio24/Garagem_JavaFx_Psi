package repository;

import model.Node;

/** Lista circular duplamente ligada das 12 posições do percurso. */
public final class LinkedNodeCircuit {
    private static final class Position {
        private final String name;
        private Node node;
        private Position next;
        private Position previous;

        private Position(String name, Node node) {
            this.name = name;
            this.node = node;
        }
    }

    private Position first;
    private Position last;
    private int size;

    public void add(String name, Node node) {
        Position position = new Position(name, node);
        if (first == null) {
            first = position;
            last = position;
            first.next = first;
            first.previous = first;
        } else {
            position.previous = last;
            position.next = first;
            last.next = position;
            first.previous = position;
            last = position;
        }
        size++;
    }

    /** Copia o estado antigo e aplica todos os movimentos ao mesmo tempo. */
    public void rotateSimultaneously() {
        Node[] oldState = new Node[size];
        Position current = first;
        for (int i = 0; i < size; i++) {
            oldState[i] = current.node;
            current = current.next;
        }

        current = first;
        for (int i = 0; i < size; i++) {
            current.node = oldState[(i - 1 + size) % size];
            current = current.next;
        }
    }

    public Node getNodeAt(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Índice inválido: " + index);
        }
        Position current = first;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.node;
    }

    public int size() { return size; }
}
