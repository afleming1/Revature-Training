package com.revature;

import java.util.HashMap;
import java.util.Map;

public class FirstUniqueChar {
    public static int firstUniqueWithArray(String input) {
        int[] counts = new int[26];

        for (char c : input.toCharArray()) {
            counts[c - 'a']++;
        }

        for (int i = 0; i < input.length(); i++) {
            if (counts[input.charAt(i) - 'a'] == 1) {
                return i;
            }
        }

        return -1;
    }

    public static int firstUniqueWithHashMap(String input) {
        Map<Character, Integer> counts = new HashMap<>();

        for (char c : input.toCharArray()) {
            counts.put(c, counts.getOrDefault(c, 0) + 1);
        }

        for (int i = 0; i < input.length(); i++) {
            if (counts.get(input.charAt(i)) == 1) {
                return i;
            }
        }

        return -1;
    }

    public static int firstUniqueBuiltIn(String input) {
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);

            if (input.indexOf(c) == input.lastIndexOf(c)) {
                return i;
            }
        }

        return -1;
    }
}
