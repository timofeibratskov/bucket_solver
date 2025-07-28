package org.example;

public class Solver {
    private final int target;
    private final Bucket bucket1;
    private final Bucket bucket2;
    private final Printer printer;
    private final WaterCounter waterCount;

    public void solve() {

        if (isSolver()) {
            while (bucket1.getCurrent() != target && bucket2.getCurrent() != target) {
                if (target == bucket1.getCapacity() + bucket2.getCapacity()) {
                    printer.print(String.format(Messages.TARGET_FROM_TWO_BUCKETS, bucket1.getCapacity(), bucket2.getCapacity(), target));
                    waterCount.addForCounting(target);
                    break;
                }
                if (target == bucket1.getCapacity() || target == bucket2.getCapacity()) {
                    printer.print(String.format(Messages.TARGET_FROM_ONE_BUCKET, target));
                    waterCount.addForCounting(target);
                    break;
                }
                if (bucket1.getCurrent() == 0) {
                    bucket1.fill();
                    waterCount.addForCounting(bucket1.getCurrent());
                    printer.print(String.format(Messages.FILLED_BUCKET, bucket1.getCapacity()));
                }
                if (bucket1.getCurrent() < bucket2.getCapacity()) {
                    printer.print(String.format(Messages.POURED_WATER, bucket2.pourInto(bucket1), bucket1.getCapacity(), bucket2.getCapacity()));
                } else {
                    printer.print(String.format(Messages.POURED_WATER, bucket1.pourInto(bucket2), bucket2.getCapacity(), bucket1.getCapacity()));
                }
                printer.print(String.format(Messages.CURRENT_BUCKET_STATE, bucket1, bucket2));
                if (bucket2.getCurrent() == bucket2.getCapacity()) {
                    bucket2.empty();
                    printer.print(String.format(Messages.EMPTIED_BUCKET, bucket2.getCapacity()));
                }
            }
            printer.print(Messages.SOLVED);
            printer.print(String.format(Messages.WATER_USED, waterCount.getWaterCount()));
        } else {
            printer.print(Messages.NO_SOLUTION);
        }
    }

    public boolean isSolver() {
        if (target == 0)
            return false;
        if (bucket1.getCapacity() + bucket2.getCapacity() < target)
            return false;
        return target % MathUtils.gcd(bucket1.getCapacity(), bucket2.getCapacity()) == 0;
    }

    public Solver(int target, int capacity1, int capacity2, Printer printer) {
        this.target = target;
        this.bucket1 = new Bucket(capacity1);
        this.bucket2 = new Bucket(capacity2);
        this.printer = printer;
        this.waterCount = new WaterCounter();
    }
}
