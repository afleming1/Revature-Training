package com.leetcode;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

public class PalindromeNumberTests {
    @ParameterizedTest
    @MethodSource("palindromeTestCases")
    public void testPalindromeNumber(int x, boolean expected) {
        boolean actual = isPalindrome(x);

        Assertions.assertEquals(expected, actual);
    }

    private static Stream<Arguments> palindromeTestCases() {
        return Stream.of(
            Arguments.of(121, true),
            Arguments.of(-121, false),
            Arguments.of(10, false)
        );
    }

    private boolean isPalindrome(int x) {
        if (x < 0 || (x % 10 == 0 && x != 0)) {
            return false;
        }

        int reversed = 0;

        while (x > reversed) {
            reversed = (reversed * 10) + (x % 10);

            x /= 10;
        }

        return x == reversed || x == reversed / 10;
    }
}
