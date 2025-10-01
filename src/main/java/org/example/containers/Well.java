package org.example.containers;

public class Well extends WaterContainer {

    private final WaterCounter counter;

    public Well() {
        super(Integer.MAX_VALUE);
        this.current = this.getCapacity();
        this.counter = new WaterCounter();
    }

    @Override
    public int pourInto(EmptyableContainer bucket) {
        bucket.fill();
        int amount = bucket.getCapacity();
        this.current -= amount;
        counter.add(amount);
        this.fill();
        return amount;
    }

    public int getWaterCount() {
        return counter.getWaterCount();
    }

    private static class WaterCounter {
        private int waterCount = 0;

        private void add(int amount) {
            waterCount += amount;
        }

        private int getWaterCount() {
            return waterCount;
        }
    }
}
