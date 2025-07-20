package org.example;

public class WaterCounter {
    private int waterCount;

    public WaterCounter() {
        waterCount = 0;
    }

    public void addForCounting(int volume) {
        waterCount += volume;
    }

    public int getWaterCount() {
        return waterCount;
    }
}
