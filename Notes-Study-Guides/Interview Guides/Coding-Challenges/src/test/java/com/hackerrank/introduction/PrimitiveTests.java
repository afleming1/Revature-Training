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

public class PrimitiveTests {
    private final InputStream inputStream = System.in;
    private final PrintStream printStream = System.out;

    private ByteArrayOutputStream outputStream;

    @BeforeEach
    public void setUpStreams() {
        outputStream = new ByteArrayOutputStream();

        System.setOut(new PrintStream(outputStream, true));
    }

    @AfterEach
    public void restoreStreams() {
        System.setIn(inputStream);
        System.setOut(printStream);
    }

    @ParameterizedTest
    @MethodSource("primitiveTestCases")
    public void testPrimitives(List<String> inputLines, List<String> expectedLines) {
        String input = String.join(System.lineSeparator(), inputLines);
        String expected = String.join(System.lineSeparator(), expectedLines) + System.lineSeparator();

        System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));

        primitive();

        String actual = outputStream.toString(StandardCharsets.UTF_8);

        printStream.println(actual);

        Assertions.assertEquals(expected, actual);
    }

    private static Stream<Arguments> primitiveTestCases() {
        return Stream.of(
                Arguments.of(
                        List.of("5", "-150", "15000", "1500000000", "213333333333333333333333333333333333", "-100000000000000"),
                        List.of(
                                "-150 can be fitted in:",
                                "* short",
                                "* int",
                                "* long",
                                "15000 can be fitted in:",
                                "* short",
                                "* int",
                                "* long",
                                "1500000000 can be fitted in:",
                                "* int",
                                "* long",
                                "213333333333333333333333333333333333 can't be fitted anywhere.",
                                "-100000000000000 can be fitted in:",
                                "* long"
                        )
                )
        );
    }

    private void primitive() {
        Scanner scanner = new Scanner(System.in);

        int t = scanner.nextInt();

        for (int i = 0; i < t; i++) {
            String n = scanner.next();

            try {
                long value = Long.parseLong(n);
                System.out.println(n + " can be fitted in:");

                if (value >= Byte.MIN_VALUE && value <= Byte.MAX_VALUE) {
                    System.out.println("* byte");
                }

                if (value >= Short.MIN_VALUE && value <= Short.MAX_VALUE) {
                    System.out.println("* short");
                }

                if (value >= Integer.MIN_VALUE && value <= Integer.MAX_VALUE) {
                    System.out.println("* int");
                }

                System.out.println("* long");
            } catch (NumberFormatException e) {
                System.out.println(n + " can't be fitted anywhere.");
            }
        }

        scanner.close();
    }
}