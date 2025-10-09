package org.example.solvers;

import org.example.Messages;
import org.example.Printer;
import org.example.containers.EmptyableContainer;
import org.example.containers.LeakyBucket;
import org.example.containers.Well;

public class LeakyBucketSolver implements Solver {
    private final int target;
    private final EmptyableContainer bucket1;
    private final EmptyableContainer bucket2;
    private final Printer printer;
    private final Well well;

    public LeakyBucketSolver(int target, int capacity1, int capacity2, Printer printer) {
        this.target = target;
        this.bucket1 = new LeakyBucket(capacity1);
        this.bucket2 = new LeakyBucket(capacity2);
        this.printer = printer;
        this.well = new Well();
    }

    @Override
    public boolean isSolver() {
        if (Math.max(bucket1.getCapacity(), bucket2.getCapacity()) < target)
            return false;
        if (target == bucket1.getCapacity() && bucket2.getCapacity() == target)
            return false;
        return true;
    }

    @Override
    public void solve() {
        if (isSolver()) {
            if (bucket1.getCapacity() - 1 == target || bucket2.getCapacity() - 1 == target) {
                printer.print(String.format(Messages.TARGET_FROM_ONE_CONTAINER, target + 1));
                well.pourInto(bucket1.getCapacity() - 1 == target ? bucket1 : bucket2);
            }
            while (target != bucket1.getCurrent() && target != bucket2.getCurrent()) {
                if (bucket1.getCurrent() == 0) {
                    well.pourInto(bucket1);
                    printer.print(String.format(Messages.FILLED_CONTAINER, bucket1.getCapacity()));
                }
                printer.print(String.format(Messages.POURED_WATER, bucket1.pourInto(bucket2), bucket2.getCapacity(), bucket1.getCapacity()));
                printer.print(String.format(Messages.CURRENT_CONTAINER_STATE, bucket1, bucket2));
            }
            printer.print(Messages.SOLVED);
            printer.print(String.format(Messages.WATER_USED, well.getWaterCount()));
        } else {
            printer.print(String.format(Messages.NO_SOLUTION));
        }
    }
}
