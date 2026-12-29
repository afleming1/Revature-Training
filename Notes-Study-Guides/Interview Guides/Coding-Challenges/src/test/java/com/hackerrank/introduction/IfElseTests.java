package com.hackerrank.introduction;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

public class IfElseTests {
    @ParameterizedTest
    @MethodSource("ifElseTestCases")
    public void testIfElse(int n, String expected) {
        Object actual = ifElse(n);

        Assertions.assertEquals(expected, actual);
    }

    private static Stream<Arguments> ifElseTestCases() {
        return Stream.of(
            Arguments.of(3, "Weird"),
            Arguments.of(24, "Not Weird")
        );
    }

    private String ifElse(int n) {
        if (n % 2 != 0) {
            return "Weird";
        } else if (n >= 2 && n <= 5) {
            return "Not Weird";
        } else if (n >= 6 && n <= 20) {
            return "Weird";
        } else if (n > 20) {
            return "Not Weird";
        }

        return "";
    }
}
