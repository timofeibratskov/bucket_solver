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
        this.current -= bucket.getCapacity();
        return counter.count(this);
    }

//    public void resetCounter() {
//        counter.reset();
//    }

    public int getAvailableWater() {
        return this.current;
    }

    public int getWaterCount() {
        return counter.getWaterCount();
    }

    private class WaterCounter {
        private int waterCount = 0;

        private int count(Well well) {
            int amount = well.getCapacity() - well.getAvailableWater();
            waterCount += amount;
            well.fill();
            return amount;
        }

        private int getWaterCount() {
            return waterCount;
        }

        private void reset() {
            waterCount = 0;
        }
    }
}
