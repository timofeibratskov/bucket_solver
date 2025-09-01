package org.example.container;


public class Bucket extends AbstractContainer {

    private int current;

    public Bucket(int capacity) {
        super(capacity);
        this.current = 0;
    }

    @Override
    void fill() {
        this.current = getCapacity();
    }

    public void empty() {
        this.current = 0;
    }

    public int getCurrent() {
        return current;
    }

    //    @Override
//    public int pourInto(Bucket other) {
//        if (this.current - other.getCurrent() < other.getCapacity()) {
//            int availableSpace = this.getCapacity() - this.getCurrent();
//            int amount = Math.min(availableSpace, other.getCurrent());
//            other.empty();
//            this.setCurrent(this.getCurrent() + amount);
//            return amount;
//        } else {
//            int availableSpace = other.getCapacity() - other.getCurrent();
//            int amount = Math.min(availableSpace, this.getCurrent());
//            other.fill();
//            this.setCurrent(getCurrent() - amount);
//            return amount;
//        }
//    }
    @Override
    public int pourInto(Bucket other) {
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

    @Override
    public String toString() {
        return this.getCurrent() + "/" + this.getCapacity();
    }
}

