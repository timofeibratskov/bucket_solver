package org.example.containers;

public abstract class WaterContainer {
    private final int capacity;
    protected int current;

    WaterContainer(int capacity) {
        this.capacity = capacity;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getCurrent() {
        return current;
    }

    void fill() {
        this.current = getCapacity();
    }

    public abstract int pourInto(EmptyableContainer container);
}
