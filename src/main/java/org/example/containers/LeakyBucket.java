package org.example.containers;

public class LeakyBucket extends EmptyableContainer {

    public LeakyBucket(int capacity) {
        super(capacity);
    }

    @Override
    void fill() {
        this.current = getCapacity() - 1;
    }

    @Override
    public int pourInto(EmptyableContainer other) {
        if (this.getCapacity() < other.getCapacity()) {
            int availableSpace = this.getCapacity() - this.getCurrent();
            int amount = Math.min(availableSpace, other.getCurrent());
            other.empty();
            this.current += getCapacity() == amount + current ? amount - 1 : amount;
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
