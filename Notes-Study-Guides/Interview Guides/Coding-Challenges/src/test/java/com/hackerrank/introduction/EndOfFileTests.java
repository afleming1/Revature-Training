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

public class EndOfFileTests {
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
    @MethodSource("endOfFileTestCases")
    public void testEndOfFile(List<String> inputLines, List<String> expectedLines) {
        String input = String.join(System.lineSeparator(), inputLines);
        String expected = String.join(System.lineSeparator(), expectedLines) + System.lineSeparator();

        System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));

        endOfFile();

        String actual = outputStream.toString(StandardCharsets.UTF_8);

        printStream.println(actual);

        Assertions.assertEquals(expected, actual);
    }

    private static Stream<Arguments> endOfFileTestCases() {
        return Stream.of(
                Arguments.of(
                        List.of("Hello world", "I am a file", "Read me until end-of-file"),
                        List.of("1 Hello world", "2 I am a file", "3 Read me until end-of-file")
                )
        );
    }

    private void endOfFile() {
        Scanner scanner = new Scanner(System.in);

        int i = 1;

        while (scanner.hasNext()) {
            System.out.println(i + " " + scanner.nextLine());

            i++;
        }

        scanner.close();
    }
}
