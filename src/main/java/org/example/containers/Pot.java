package org.example.containers;

public class Pot extends EmptyableContainer implements Boilable {


    public Pot(int capacity) {
        super(capacity);
    }

    @Override
    public void boil() {
        if (this.current - 1 >= 0) {
            this.current -= 1;
        }
    }
}
