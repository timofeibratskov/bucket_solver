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
            "2,3,5,4,yes",
            "2,1,2,1,yes",
            "2,7,3,1,yes",
            "2,8,12,4,yes",
            "2,8,8,8,yes",
            "2,2,2,4,no",
            "2,2,4,3,no",
            "2,5,10,6,no",
            "2,7,14,5,no",
            "2,3,6,2,no",
            "2,1,1,3,no"
    })
    void bucketTestSolver(String isLeakyBuckets, String capacity1, String capacity2, String target, String expected) {
        String input = String.join("\n",isLeakyBuckets, capacity1, capacity2, target) + "\n";
        String output = runMyInput(input);
        if (expected.equals("yes")) {
            assertTrue(output.contains("Решено!"), "Ожидалось 'Решено!' для ввода: " + input);
        } else {
            assertTrue(output.contains("Нет решения!"), "Ожидалось 'Нет решения!' для ввода: " + input);
        }
    }@ParameterizedTest
    @CsvSource({
            "1,3,5,4,yes",
            "1,1,2,1,yes",//problem
            "1,7,3,1,yes",
            "1,8,12,4,yes",
            "1,8,8,8,no",
            "1,2,2,4,no",//problem
            "1,2,4,3,yes",
            "1,5,10,6,yes",
            "1,7,14,5,yes",
            "1,3,6,2,yes",
            "1,1,1,3,no"
    })
    void leakyBucketTestSolver(String isLeakyBuckets, String capacity1, String capacity2, String target, String expected) {
        String input = String.join("\n",isLeakyBuckets, capacity1, capacity2, target) + "\n";
        String output = runMyInput(input);
        if (expected.equals("yes")) {
            assertTrue(output.contains("Решено!"), "Ожидалось 'Решено!' для ввода: " + input);
        } else {
            assertTrue(output.contains("Нет решения!"), "Ожидалось 'Нет решения!' для ввода: " + input);
        }
    }
}
