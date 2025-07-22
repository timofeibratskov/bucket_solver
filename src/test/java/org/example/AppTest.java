package org.example;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.io.*;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class AppTest {

    private String runMyInput(String input) {
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        try {
            System.setIn(new ByteArrayInputStream(input.getBytes()));
            System.setOut(new PrintStream(outContent));

            new App().run();
            return outContent.toString();
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
    }

    @ParameterizedTest
    @CsvSource({
            "3,5,4,yes",
            "1,2,1,yes",
            "7,3,1,yes",
            "8,12,4,yes",
            "8,8,8,yes",
            "2,2,4,yes",
            "2,4,3,no",
            "5,10,6,no",
            "7,14,5,no",
            "3,6,2,no",
            "1,1,3,no"
    })
    void testSolver(String capacity1, String capacity2, String target, String expected) {
        String input = String.join("\n", capacity1, capacity2, target) + "\n";
        String output = runMyInput(input);
        if (expected.equals("yes")) {
            assertTrue(output.contains("Решено!"), "Ожидалось 'Решено!' для ввода: " + input);
        } else {
            assertTrue(output.contains("Нет решения!"), "Ожидалось 'Нет решения!' для ввода: " + input);
        }
    }
}
