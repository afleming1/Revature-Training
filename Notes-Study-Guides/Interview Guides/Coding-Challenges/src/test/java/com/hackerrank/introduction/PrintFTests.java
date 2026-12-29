package com.hackerrank.introduction;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Stream;

public class PrintFTests {
    private final InputStream inputStream = System.in;
    private final PrintStream printStream = System.out;

    private ByteArrayOutputStream outputStream;

    @BeforeEach
    public void setUpStreams() {
        outputStream = new ByteArrayOutputStream();

        System.setOut(new PrintStream(outputStream, true, StandardCharsets.UTF_8));
    }

    @AfterEach
    public void restoreStreams() {
        System.setIn(inputStream);
        System.setOut(printStream);
    }

    @ParameterizedTest
    @MethodSource("printFTestCases")
    public void testPrintF(List<String> inputLines, List<String> expectedLines) {
        String input = String.join(System.lineSeparator(), inputLines);
        String expected = String.join(System.lineSeparator(), expectedLines) + System.lineSeparator();

        System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));

        printF();

        String actual = outputStream.toString(StandardCharsets.UTF_8);

        Assertions.assertEquals(expected, actual);
    }

    private static Stream<Arguments> printFTestCases() {
        return Stream.of(
                Arguments.of(
                        List.of("java 100", "cpp 65", "python 50"),
                        List.of(
                                "================================",
                                "java           100",
                                "cpp            065",
                                "python         050",
                                "================================"
                        )
                )
        );
    }

    private void printF() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=".repeat(32));

        while (scanner.hasNext()) {
            String language = scanner.next();
            int score = scanner.nextInt();

            System.out.printf("%-15s%03d%n", language, score);
        }

        System.out.println("=".repeat(32));

        scanner.close();
    }
}
