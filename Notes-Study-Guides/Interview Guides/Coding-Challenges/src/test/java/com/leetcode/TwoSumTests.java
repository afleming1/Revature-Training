package com.leetcode;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

public class TwoSumTests {
    @ParameterizedTest
    @MethodSource("twoSumTestCases")
    public void testTwoSum(int[] nums, int target, int[] expected) {
        int[] actual = twoSum(nums, target);

        Assertions.assertArrayEquals(expected, actual);
    }

    private static Stream<Arguments> twoSumTestCases() {
        return Stream.of(
            Arguments.of(new int[] {2, 7, 11, 15}, 9, new int[] {0, 1}),
            Arguments.of(new int[] {3, 2, 4}, 6, new int[] {1, 2}),
            Arguments.of(new int[] {3, 3}, 6, new int[] {0, 1})
        );
    }

    private int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            if (seen.containsKey(complement)) {
                return new int[] {seen.get(complement), i};
            }

            seen.put(nums[i], i);
        }

        return new int[0];
    }
}
