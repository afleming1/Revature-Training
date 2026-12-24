package com.revature;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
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
    }

    private static List<Integer> generateRandomList(int size, int bound) {
        Random random = new Random();

        List<Integer> list = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            list.add(random.nextInt(bound));
        }

        return list;
    }
}
