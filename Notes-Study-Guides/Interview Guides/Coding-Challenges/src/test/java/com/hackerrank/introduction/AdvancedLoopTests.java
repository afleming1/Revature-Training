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

public class AdvancedLoopTests {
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
    @MethodSource("advancedLoopTestCases")
    public void testAdvancedLoop(List<String> inputLines, List<String> expectedLines) {
        String input = String.join(System.lineSeparator(), inputLines);
        String expected = String.join(System.lineSeparator(), expectedLines) + System.lineSeparator();

        System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));

        advancedLoop();

        String actual = outputStream.toString(StandardCharsets.UTF_8);

        Assertions.assertEquals(expected, actual);
    }

    private static Stream<Arguments> advancedLoopTestCases() {
        return Stream.of(
                Arguments.of(
                        List.of("2", "0 2 10", "5 3 5"),
                        List.of("2 6 14 30 62 126 254 510 1022 2046", "8 14 26 50 98")
                )
        );
    }

    private void advancedLoop() {
        Scanner scanner = new Scanner(System.in);

        int q = scanner.nextInt();

        for (int i = 0; i < q; i++) {
            int a = scanner.nextInt();
            int b = scanner.nextInt();

            int n = scanner.nextInt();

            int currentSum = a;
            int powerOfTwo = 1;

            for (int j = 0; j < n; j++) {
                currentSum += powerOfTwo * b;

                if (j > 0) {
                    System.out.print(" ");
                }

                System.out.print(currentSum);

                powerOfTwo *= 2;
            }

            System.out.println();
        }

        scanner.close();
    }
}
