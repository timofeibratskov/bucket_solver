package org.example.solvers;

import org.example.MathUtils;
import org.example.Messages;
import org.example.Printer;
import org.example.containers.Bucket;
import org.example.containers.EmptyableContainer;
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

        }
    }

    @Override
    public boolean isSolver() {
        if (Math.max(bucket1.getCapacity(), bucket2.getCapacity()) < target)
            return false;
        if (bucket1 instanceof Bucket || bucket2 instanceof Bucket)
            return target % MathUtils.gcd(bucket1.getCapacity(), bucket2.getCapacity()) == 0;
        if (target == bucket1.getCapacity() && bucket2.getCapacity() == target)
            return false;



        return true;
    }
}
