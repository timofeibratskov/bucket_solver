package org.example;

import java.util.Scanner;

public class App {
    private final Scanner scanner;
    private final Printer printer;

    public App() {
        this.scanner = new Scanner(System.in);
        this.printer = new Printer();
    }

    public void run() {
        int isLeakyBuckets = InputHandler.getInteger(scanner, printer, String.format(Messages.LEAKY_BUCKET_OR_NOT));
        int capacity1 = InputHandler.getInteger(scanner, printer, String.format(Messages.INPUT_VOLUME_FOR_BUCKET, 1));
        int capacity2 = InputHandler.getInteger(scanner, printer, String.format(Messages.INPUT_VOLUME_FOR_BUCKET, 2));
        int target = InputHandler.getInteger(scanner, printer, Messages.INPUT_TARGET);

        Solver solver;

        if (isLeakyBuckets == 1) {
            solver = capacity1 > capacity2 ? new LeakyBucketSolver(target, capacity1, capacity2, printer) : new LeakyBucketSolver(target, capacity2, capacity1, printer);
        } else {
            solver = capacity1 > capacity2 ? new BucketSolver(target, capacity1, capacity2, printer) : new BucketSolver(target, capacity2, capacity1, printer);
        }

        solver.solve();
    }
}
