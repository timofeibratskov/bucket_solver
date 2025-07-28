package org.example;

import java.util.Scanner;
import java.util.InputMismatchException;

public class App {
    private final Scanner scanner;
    private final Printer printer;

    public App() {
        this.scanner = new Scanner(System.in);
        this.printer = new Printer();
    }

    public void run() {
        int capacity1 = getInteger(String.format(Messages.INPUT_VOLUME_FOR_BUCKET,1));
        int capacity2 = getInteger(String.format(Messages.INPUT_VOLUME_FOR_BUCKET,2));
        int target = getInteger(Messages.INPUT_TARGET);
        Solver solver;
        if (capacity1 > capacity2) {
            solver = new Solver(target, capacity1, capacity2, printer);
        } else {
            solver = new Solver(target, capacity2, capacity1, printer);
        }
        solver.solve();
    }

    public int getInteger(String message) {
        int value;
        while (true) {
            try {
                printer.print(message);
                value = scanner.nextInt();
                if (value > 0) {
                    return value;
                } else printer.print(Messages.NEGATIVE_INPUT);
            } catch (InputMismatchException e) {
                printer.print(Messages.INVALID_INPUT);
                scanner.next();
            }
        }
    }
}
