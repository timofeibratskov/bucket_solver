package org.example.container;

public class Well extends AbstractContainer {

    private final WaterCounter counter;
    private int availableWater;

    public Well() {
        super();
        this.availableWater = this.getCapacity();
        this.counter = new WaterCounter();
    }

    @Override
    void fill() {
        this.availableWater = getCapacity();
    }

    @Override
    public <T extends AbstractBucket> int pourInto(T bucket) {
        bucket.fill();
        this.availableWater -= bucket.getCapacity();
        return counter.count(this);
    }

    public void resetCounter() {
        counter.reset();
    }

    public int getAvailableWater() {
        return this.availableWater;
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
