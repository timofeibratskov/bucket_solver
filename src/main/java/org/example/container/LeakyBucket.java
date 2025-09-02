package org.example.container;

public class LeakyBucket extends AbstractBucket {

    public LeakyBucket(int capacity) {
        super(capacity);
    }

    @Override
    void fill() {
        this.current = getCapacity() - 1;
    }

    @Override
    public String toString() {
        return this.getCurrent() + "/" + this.getCapacity();
    }
}
