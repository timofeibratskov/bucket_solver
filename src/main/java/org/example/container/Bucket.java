package org.example.container;


public class Bucket extends AbstractBucket {

    public Bucket(int capacity) {
        super(capacity);
    }

    @Override
    void fill() {
        this.current = getCapacity();
    }

    @Override
    public int pourInto(AbstractBucket other) {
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

