package org.example.solvers;

import org.example.MathUtils;
import org.example.Messages;
import org.example.Printer;
import org.example.containers.Bucket;
import org.example.containers.Well;

public class BucketSolver implements Solver {
    private final int target;
    private final Bucket bucket1;
    private final Bucket bucket2;
    private final Printer printer;
    private final Well well;

    @Override
    public boolean isSolver() {
        if (Math.max(bucket1.getCapacity(), bucket2.getCapacity()) < target)
            return false;
        return target % MathUtils.gcd(bucket1.getCapacity(), bucket2.getCapacity()) == 0;
    }

    public BucketSolver(int target, int capacity1, int capacity2, Printer printer) {
        this.target = target;
        this.bucket1 = new Bucket(capacity1);
        this.bucket2 = new Bucket(capacity2);
        this.printer = printer;
        this.well = new Well();
    }

    @Override
    public void solve() {
        if (isSolver()) {
            if (target == bucket1.getCapacity() || target == bucket2.getCapacity()) {
                printer.print(String.format(Messages.TARGET_FROM_ONE_CONTAINER, target));
                well.pourInto(bucket1.getCapacity() == target ? bucket1 : bucket2);
            }
            while (bucket1.getCurrent() != target && bucket2.getCurrent() != target) {
                if (bucket2.getCurrent() == bucket2.getCapacity()) {
                    bucket2.empty();
                    printer.print(String.format(Messages.EMPTIED_CONTAINER, bucket2.getCapacity()));
                }
                if (bucket1.getCurrent() == 0) {
                    well.pourInto(bucket1);
                    printer.print(String.format(Messages.FILLED_CONTAINER, bucket1.getCapacity()));
                }
                if (bucket1.getCurrent() < bucket2.getCapacity()) {
                    printer.print(String.format(Messages.POURED_WATER, bucket2.pourInto(bucket1), bucket1.getCapacity(), bucket2.getCapacity()));
                } else {
                    printer.print(String.format(Messages.POURED_WATER, bucket1.pourInto(bucket2), bucket2.getCapacity(), bucket1.getCapacity()));
                }
                printer.print(String.format(Messages.CURRENT_CONTAINER_STATE, bucket1, bucket2));
            }
            printer.print(Messages.SOLVED);
            printer.print(String.format(Messages.WATER_USED, well.getWaterCount()));
        } else {
            printer.print(Messages.NO_SOLUTION);
        }
    }
}
