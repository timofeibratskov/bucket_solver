package org.example;

import org.example.containers.EmptyableContainer;
import org.example.factories.ContainerFactoryProvider;
import org.example.solvers.UniversalSolver;

import java.util.Scanner;

public class App {
    private final Scanner scanner;
    private final Printer printer;

    public App() {
        this.scanner = new Scanner(System.in);
        this.printer = new Printer();
    }

    public void run() {
        int capacity1 = InputHandler.getInteger(scanner, printer, String.format(Messages.INPUT_VOLUME_FOR_CONTAINER, 1));
        int inp1 = InputHandler.getInteger(scanner, printer, Messages.INPUT_CHOICE_FOR_CONTAINER);
        EmptyableContainer container1 = ContainerFactoryProvider.getFactory(inp1).createContainer(capacity1);

        int capacity2 = InputHandler.getInteger(scanner, printer, String.format(Messages.INPUT_VOLUME_FOR_CONTAINER, 2));
        int inp2 = InputHandler.getInteger(scanner, printer, Messages.INPUT_CHOICE_FOR_CONTAINER);
        EmptyableContainer container2 = ContainerFactoryProvider.getFactory(inp2).createContainer(capacity2);

        int target = InputHandler.getInteger(scanner, printer, Messages.INPUT_TARGET);

        UniversalSolver solver;
        if (container1.getCapacity() > container2.getCapacity()) {
            solver = new UniversalSolver(target, container1, container2, printer);
        } else {
            solver = new UniversalSolver(target, container2, container1, printer);
        }
        solver.solve();
    }
}