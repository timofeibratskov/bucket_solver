package org.example;

import java.util.Scanner;
import java.util.InputMismatchException;

public class InputHandler {
    public static int getInteger(Scanner scanner, Printer printer, String message) {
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
