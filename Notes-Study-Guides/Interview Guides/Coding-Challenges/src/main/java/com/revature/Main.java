package com.revature;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();

        int listSize = 12;
        int maxVal = 15;

        List<Integer> list1 = generateRandomList(listSize, maxVal);
        System.out.println("1. Stream / Distinct");
        System.out.println("   Original: " + list1.stream().sorted().toList());
        System.out.println("   Unique: " + RemoveDuplicates.remoteWithStream(list1).stream().sorted().toList());
        System.out.println();

        List<Integer> list2 = generateRandomList(listSize, maxVal);
        System.out.println("2. Manual HashSet Tracking (In-Place)");
        System.out.println("   Original: " + list2.stream().sorted().toList());
        RemoveDuplicates.removeWithHashSetInPlace(list2);
        System.out.println("   Unique: " + list2.stream().sorted().toList());
        System.out.println();

        List<Integer> list3 = generateRandomList(listSize, maxVal);
        System.out.println("3. Two Pointers");
        System.out.println("   Original: " + list3.stream().sorted().toList());
        System.out.println("   Unique: " + RemoveDuplicates.remoteWithTwoPointers(list3).stream().sorted().toList());
        System.out.println();

        List<Integer> list4 = generateRandomList(listSize, maxVal);
        System.out.println("4. Nested Loops (Brute Force)");
        System.out.println("   Original: " + list4.stream().sorted().toList());
        RemoveDuplicates.removeWithNestedLoops(list4);
        System.out.println("   Unique: " + list4.stream().sorted().toList());
        System.out.println();

        String randomStr = generateRandomString(10, random);
        System.out.println("5. First Unique Character");
        System.out.printf("   Input: %s\n", randomStr);
        System.out.println("   Frequency Array: " + FirstUniqueChar.firstUniqueWithArray(randomStr));
        System.out.println("   HashMap: " + FirstUniqueChar.firstUniqueWithHashMap(randomStr));
        System.out.println("   Built-In indexOf: " + FirstUniqueChar.firstUniqueBuiltIn(randomStr));
        System.out.println();

        randomStr = generateRandomString(8, random);
        String messyPhrase = "A man, a plan, a canal: Panama!";
        System.out.println("6. Reverse String");
        System.out.println("   Original: " + randomStr);
        System.out.println("   StringBuilder: " + ReverseString.reverseWithStringBuilder(randomStr));
        System.out.println("   Two Pointers: " + ReverseString.reverseWithTwoPointers(randomStr));
        System.out.println("   Backward Loop: " + ReverseString.reverseWithBackwardLoop(randomStr));
        System.out.println("   Recursive: " + ReverseString.reverseRecursive(randomStr));
        System.out.println();

        String palindromeCandidate = generateRandomPalindrome(7, random);
        System.out.println("7. Valid Palindrome");
        System.out.println("   Random Palindrome: " + palindromeCandidate);
        System.out.println("   Simple Two Pointer: " + ValidPalindrome.isPalindromeSimple(palindromeCandidate));
        System.out.println("   Alphanumeric Two Pointer: " + ValidPalindrome.isPalindromeAlphanumeric(palindromeCandidate));
        System.out.println("   Clean & Reverse: " + ValidPalindrome.isPalindromeWithCleanReverse(palindromeCandidate));
        System.out.println();

        System.out.println("   Messy Phrase: " + messyPhrase);
        System.out.println("   Simple Two Pointer: " + ValidPalindrome.isPalindromeSimple(messyPhrase));
        System.out.println("   Alphanumeric Two Pointer: " + ValidPalindrome.isPalindromeAlphanumeric(messyPhrase));
        System.out.println("   Clean & Reverse: " + ValidPalindrome.isPalindromeWithCleanReverse(messyPhrase));
        System.out.println();
    }

    private static List<Integer> generateRandomList(int size, int bound) {
        Random random = new Random();

        List<Integer> list = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            list.add(random.nextInt(bound));
        }

        return list;
    }

    private static String generateRandomString(int length, Random random) {
        StringBuilder sb = new StringBuilder(length);

        for (int i = 0; i < length; i++) {
            sb.append((char) ('a' + random.nextInt(6)));
        }

        return sb.toString();
    }

    private static String generateRandomPalindrome(int length, Random random) {
        char[] chars = new char[length];

        for (int i = 0; i <= length / 2; i++) {
            char c = (char) ('a' + random.nextInt(26));
            chars[i] = c;
            chars[length - i - 1] = c;
        }

        return new String(chars);
    }
}
