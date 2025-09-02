package org.example.container;

public abstract class AbstractBucket extends AbstractContainer {
    protected int current;

    public AbstractBucket(int capacity) {
        super(capacity);
        this.current = 0;
    }

    public int getCurrent() {
        return this.current;
    }

    public void empty() {
        this.current = 0;
    }

    @Override
    public <T extends AbstractBucket> int pourInto(T other) {
        if (this.current - other.getCurrent() < other.getCapacity()) {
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
