package org.example.container;

public class Well extends AbstractContainer {

    private final WaterCounter counter;

    public Well() {
        this.counter = new WaterCounter();
    }

    @Override
    public int pourInto(Bucket bucket) {
        int c = bucket.getCapacity() - bucket.getCurrent();
        counter.add(c);
        bucket.fill();
        return c;
    }

    public void reset(){
        counter.reset();
    }

    public int getWaterCount() {
        return counter.getWaterCount();
    }

    private class WaterCounter {
        private int waterCount = 0;

        private void add(int amount) {
            waterCount += amount;
        }

        int getWaterCount() {
            return waterCount;
        }

        private void reset() {
            waterCount = 0;
        }
    }
}
