package com.revature;

public class ReverseString {
    public static String reverseWithStringBuilder(String input) {
        if (input == null || input.isEmpty()) {
            return null;
        }

        return new StringBuilder(input).reverse().toString();
    }

    public static String reverseWithTwoPointers(String input) {
        if (input == null || input.isEmpty()) {
            return null;
        }

        char[] chars = input.toCharArray();

        int left = 0;
        int right = input.length() - 1;

        while (left < right) {
            char temp = chars[right];

            chars[left] = chars[right];
            chars[right] = temp;

            left++;
            right--;
        }

        return new String(chars);
    }

    public static String reverseWithBackwardLoop(String input) {
        if (input == null || input.isEmpty()) {
            return null;
        }

        StringBuilder reversed = new StringBuilder(input.length());

        for (int i = input.length() - 1; i >= 0; i--) {
            reversed.append(input.charAt(i));
        }

        return reversed.toString();
    }

    public static String reverseRecursive(String input) {
        if (input == null || input.length() <= 1) {
            return input;
        }

        return reverseRecursive(input.substring(1)) + input.charAt(0);
    }
}
