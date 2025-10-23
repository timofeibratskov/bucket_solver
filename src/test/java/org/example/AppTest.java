package org.example;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.io.PrintStream;
import java.io.InputStream;
import java.io.ByteArrayOutputStream;
import java.io.ByteArrayInputStream;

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
            "1,1,1,2,1,yes",
            "1,5,1,3,4,yes",
            "1,7,1,3,1,yes",
            "1,8,1,12,4,yes",
            "1,8,1,8,8,yes",
            "1,2,1,2,4,no",
            "1,2,1,4,3,no",
            "1,5,1,10,6,no",
            "1,7,1,14,5,no",
            "1,3,1,6,2,no",
            "1,1,1,1,3,no",
            "2,3,2,7,1,yes",
            "2,3,2,5,4,yes",
            "2,3,2,5,2,yes",
            "2,2,2,3,2,yes",
            "2,4,2,2,3,yes",
            "2,5,1,2,5,no",
            "2,5,1,2,2,yes",
    })
    void UniversalBucketTestSolver(String containerType1, String capacity1, String containerType2, String capacity2, String target, String expected) {
        String input = String.join("\n", capacity1, containerType1, capacity2, containerType2, target) + "\n";
        String output = runMyInput(input);
        if (expected.equals("yes")) {
            assertTrue(output.contains("Решено!"), "Ожидалось 'Решено!' для ввода: " + input);
        } else {
            assertTrue(output.contains("Нет решения!"), "Ожидалось 'Нет решения!' для ввода: " + input);
        }
    }
}