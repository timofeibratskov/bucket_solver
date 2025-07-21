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
        if (this == other) return 0;
        int availableSpace = other.getCapacity() - other.getCurrent();
        if (availableSpace == 0) return 0;
        else if (this.getCurrent() == availableSpace) {
            other.setCurrent(this.getCurrent());
            this.empty();
            return availableSpace;
        } else {
            int v = this.getCurrent() - availableSpace;
            other.setCurrent(this.getCurrent());
            this.empty();
            this.setCurrent(v);
            return availableSpace;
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

    public void setCurrent(int v) {
        if (v <= 0) {
            return;
        }
        if ((this.getCapacity() - this.getCurrent()) >= v) {
            this.current += v;
        } else this.fill();
    }
}

