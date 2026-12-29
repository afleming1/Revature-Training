package com.hackerrank.introduction;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

public class BasicLoopTests {
    @ParameterizedTest
    @MethodSource("basicLoopTestCases")
    public void testBasicLoops(int n, String expected) {
        Object actual = basicLoops(n);

        System.out.println(actual);

        Assertions.assertEquals(expected, actual);
    }

    private static Stream<Arguments> basicLoopTestCases() {
        return Stream.of(
                Arguments.of(2, String.join(System.lineSeparator(), List.of(
                        "2 x 1 = 2",
                        "2 x 2 = 4",
                        "2 x 3 = 6",
                        "2 x 4 = 8",
                        "2 x 5 = 10",
                        "2 x 6 = 12",
                        "2 x 7 = 14",
                        "2 x 8 = 16",
                        "2 x 9 = 18",
                        "2 x 10 = 20"
                )))
        );
    }

    private String basicLoops(int n) {
        StringBuilder result = new StringBuilder();

        for (int i = 1; i <= 10; i++) {
            result.append(String.format("%d x %d = %d%n", n, i, n * i));
        }

        return result.toString().trim();
    }
}
