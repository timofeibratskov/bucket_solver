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
    public String toString() {
        return this.getCurrent() + "/" + this.getCapacity();
    }
}
