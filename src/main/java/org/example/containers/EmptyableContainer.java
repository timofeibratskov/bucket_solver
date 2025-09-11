package org.example.containers;

public abstract class EmptyableContainer extends WaterContainer {

    public EmptyableContainer(int capacity) {
        super(capacity);
        this.current = 0;
    }
    public void empty() {
        this.current = 0;
    }

    @Override
    public String toString() {
        return this.getCurrent() + "/" + this.getCapacity();
    }

    @Override
    public int pourInto(EmptyableContainer other) {
        if (this.getCapacity() < other.getCapacity()) {
            int availableSpace = this.getCapacity() - this.getCurrent();
            int amount = Math.min(availableSpace, other.getCurrent());
            other.empty();
            this.current += amount;
            return amount;
        } else {
            int availableSpace = other.getCapacity() - other.getCurrent();
            int amount = Math.min(availableSpace, this.getCurrent());
            other.fill();
            this.current -= amount;
            return amount;
        }
    }
}
