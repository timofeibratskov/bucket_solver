package org.example.solvers;

import org.example.MathUtils;
import org.example.Messages;
import org.example.Printer;
import org.example.containers.Bucket;
import org.example.containers.EmptyableContainer;
import org.example.containers.LeakyBucket;
import org.example.containers.Well;

public class UniversalSolver implements Solver {
    private final int target;
    private final EmptyableContainer bucket1;
    private final EmptyableContainer bucket2;
    private final Printer printer;
    private final Well well;

    public UniversalSolver(int target, EmptyableContainer c1, EmptyableContainer c2, Printer printer) {
        this.target = target;
        this.bucket1 = c1;
        this.bucket2 = c2;
        this.printer = printer;
        this.well = new Well();
    }

    @Override
    public void solve() {
        if (isSolver()) {
            while (bucket1.getCurrent() != target || bucket2.getCurrent() != target) {
                if (bucket1.getCurrent() == 0) {
                    well.pourInto(bucket1);
                    printer.print(String.format(Messages.FILLED_CONTAINER, bucket1.getCapacity()));
                    printer.print(String.format(Messages.CURRENT_CONTAINER_STATE, bucket1, bucket2));
                }
                if (target == bucket1.getCurrent()) {
                    break;
                }
                if (bucket1.getCurrent() + bucket2.getCurrent() < bucket2.getCapacity()) {
                    printer.print(String.format(Messages.POURED_WATER, bucket2.pourInto(bucket1), bucket1.getCapacity(), bucket2.getCapacity()));
                } else {
                    printer.print(String.format(Messages.POURED_WATER, bucket1.pourInto(bucket2), bucket1.getCapacity(), bucket2.getCapacity()));
                }
                if (target == bucket1.getCurrent() || target == bucket2.getCurrent()) {
                    break;
                }
                if (bucket2.getCurrent() == bucket2.getCapacity()) {
                    bucket2.empty();
                    printer.print(String.format(Messages.EMPTIED_CONTAINER, bucket2.getCapacity()));
                }
                printer.print(String.format(Messages.CURRENT_CONTAINER_STATE, bucket1, bucket2));
            }
            printer.print(Messages.SOLVED);
            printer.print(String.format(Messages.WATER_USED, well.getWaterCount()));
            printer.print(String.format(Messages.CURRENT_CONTAINER_STATE, bucket1, bucket2));
        } else {
            printer.print(Messages.NO_SOLUTION);
        }
    }

    @Override
    public boolean isSolver() {
        if (Math.max(bucket1.getCapacity(), bucket2.getCapacity()) < target)
            return false;
        if (bucket1 instanceof Bucket && bucket2 instanceof Bucket)
            return target % MathUtils.gcd(bucket1.getCapacity(), bucket2.getCapacity()) == 0;
        if (target == bucket1.getCapacity() && bucket1 instanceof LeakyBucket)
            return false;
        return true;
    }
}
