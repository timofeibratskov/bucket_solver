package org.example.container;

public abstract class AbstractContainer {
    private final int capacity;

    AbstractContainer(int capacity) {
        this.capacity = capacity;
    }

    AbstractContainer() {
        this.capacity = Integer.MAX_VALUE;
    }

    public int getCapacity() {
        return capacity;
    }

    abstract void fill();

    abstract <T extends AbstractBucket> int pourInto(T bucket);
}
