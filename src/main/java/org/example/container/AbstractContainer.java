package org.example.container;

public abstract class AbstractContainer {
    private final int capacity;
    //private int current;

    AbstractContainer(int capacity) {
        this.capacity = capacity;
    }

    AbstractContainer() {
        this.capacity = Integer.MAX_VALUE;
    }

    public int getCapacity() {
        return capacity;
    }

//    public int getCurrent() {
//        return current;
//    }

//    protected void fill() {
//        current = capacity;
//    }

    //    protected void setCurrent(int amount) {
//        current = amount;
//    }
    abstract void fill();

    abstract int pourInto(Bucket bucket);
}
