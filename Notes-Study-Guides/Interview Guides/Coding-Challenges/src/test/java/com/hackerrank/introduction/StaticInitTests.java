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

public class StaticInitTests {
    private final InputStream inputStream = System.in;
    private final PrintStream printStream = System.out;

    ByteArrayOutputStream outputStream;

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
    @MethodSource("staticInitTestCases")
    public void testStaticInit(List<String> inputLines, List<String> expectedLines) {
        String input = String.join(System.lineSeparator(), inputLines);
        String expected = String.join(System.lineSeparator(), expectedLines) + System.lineSeparator();

        System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));

        staticInit();

        String actual = outputStream.toString(StandardCharsets.UTF_8);

        printStream.println(actual);

        Assertions.assertEquals(expected, actual);
    }

    private static Stream<Arguments> staticInitTestCases() {
        return Stream.of(
                Arguments.of(
                        List.of("1", "3"),
                        List.of("3")
                ),

                Arguments.of(
                        List.of("-1", "2"),
                        List.of("java.lang.Exception: Breadth and height must be positive")
                )
        );
    }

    private void staticInit() {
        Scanner scanner = new Scanner(System.in);

        int b = scanner.nextInt();
        int h = scanner.nextInt();

        if (b > 0 && h > 0) {
            System.out.println(b * h);
        } else {
            System.out.println("java.lang.Exception: Breadth and height must be positive");
        }

        scanner.close();
    }
}
