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
    public String toString() {
        return this.getCurrent() + "/" + this.getCapacity();
    }
}

