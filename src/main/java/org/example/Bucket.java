package org.example;


public class Bucket {
    private final int capacity;
    private int current;

    public void fill() {
        current = capacity;
    }

    public void empty() {
        current = 0;
    }

    public int pourInto(Bucket other) {
        int pouredAmount = other.addWater(current);
        current -= pouredAmount;
        return pouredAmount;
    }

    private int addWater(int amount) {
        int availableSpace = capacity - current;
        int added = Math.min(amount, availableSpace);
        current += added;
        return added;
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

