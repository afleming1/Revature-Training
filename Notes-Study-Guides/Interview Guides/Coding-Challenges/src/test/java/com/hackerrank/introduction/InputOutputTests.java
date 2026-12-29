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

public class InputOutputTests {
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
    @MethodSource("inputOutputTestCases")
    public void testInputOutput(List<String> inputLines, List<String> expectedLines) {
        String input = String.join(System.lineSeparator(), inputLines);
        String expected = String.join(System.lineSeparator(), expectedLines) + System.lineSeparator();

        System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));

        inputOutput();

        String actual = outputStream.toString(StandardCharsets.UTF_8);

        Assertions.assertEquals(expected, actual);
    }

    private static Stream<Arguments> inputOutputTestCases() {
        return Stream.of(
                Arguments.of(
                        List.of("42", "3.1415", "Welcome to HackerRank's Java tutorials!"),
                        List.of("String: Welcome to HackerRank's Java tutorials!", "Double: 3.1415", "Int: 42")
                )
        );
    }

    private void inputOutput() {
        Scanner scanner = new Scanner(System.in);

        int lineOne = scanner.nextInt();
        double lineTwo = scanner.nextDouble();
        scanner.nextLine();
        String lineThree = scanner.nextLine();

        scanner.close();

        System.out.println("String: " + lineThree);
        System.out.println("Double: " + lineTwo);
        System.out.println("Int: " + lineOne);
    }
}
