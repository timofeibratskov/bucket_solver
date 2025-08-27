package org.example.container;


public class Bucket extends AbstractContainer {
    private final int capacity;
    private int current;

    protected void fill() {
        current = capacity;
    }

    @Override
    public String toString() {
        return this.current + "/" + this.capacity;
    }

    public void empty() {
        current = 0;
    }

    @Override
    public int pourInto(Bucket other) {
        if (this.current - other.current < other.getCapacity()) {
            int availableSpace = this.capacity - this.current;
            int amount = Math.min(availableSpace, other.getCurrent());
            other.empty();
            this.current += amount;
            return amount;
        } else {
            int availableSpace = other.capacity - other.current;
            int amount = Math.min(availableSpace, this.getCurrent());
            other.fill();
            this.current -= amount;
            return amount;
        }
    }

    public Bucket(int capacity) {
        this.capacity = capacity;
        this.current = 0;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getCurrent() {
        return current;
    }
}

