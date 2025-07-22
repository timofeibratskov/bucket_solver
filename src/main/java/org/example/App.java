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
        int capacity1 = getInteger("Объем первого ведра (л): ");
        int capacity2 = getInteger("Объем второго ведра (л): ");
        int target = getInteger("Цель набрать (л): ");
        if (capacity1 > capacity2) {
            Solver solver = new Solver(target, capacity1, capacity2, printer);
            solver.solve();
        } else {
            Solver solver = new Solver(target, capacity2, capacity1, printer);
            solver.solve();
        }
    }


    public int getInteger(String message) {
        int value;
        while (true) {
            try {
                printer.print(message);
                value = scanner.nextInt();
                if (value > 0) {
                    return value;
                } else printer.print("Ошибка. Число ниже нуля. Повтори ввод.");
            } catch (InputMismatchException e) {
                printer.print("Ошибка: Некорректный ввод. Пожалуйста, введите целое число.");
                scanner.next();
            }
        }
    }
}
