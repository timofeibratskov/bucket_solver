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
        int capacity1 = InputHandler.getInteger(scanner, printer, String.format(Messages.INPUT_VOLUME_FOR_BUCKET, 1));
        int capacity2 = InputHandler.getInteger(scanner, printer, String.format(Messages.INPUT_VOLUME_FOR_BUCKET, 2));
        int target = InputHandler.getInteger(scanner, printer, Messages.INPUT_TARGET);

        Solver solver;
        if (capacity1 > capacity2) {
            solver = new Solver(target, capacity1, capacity2, printer);
        } else {
            solver = new Solver(target, capacity2, capacity1, printer);
        }
        solver.solve();
    }
}
