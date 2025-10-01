package org.example.containers;

public class Flask extends EmptyableContainer implements Boilable, Condensable {

    public Flask(int capacity) {
        super(capacity);
    }

    @Override
    public void boil() {
        if (this.current - 1 >= 0) {
            this.current -= 1;
        }
    }

    @Override
    public void condense() {
        if (getCapacity() >= this.current + 1) {
            this.current += 1;
        }
    }
}
