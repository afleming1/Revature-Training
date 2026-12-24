package com.revature;

import java.util.*;

public class RemoveDuplicates {
    /**
     * Remove duplicates from a list using a stream
     * @param list The list to remove duplicates from
     * @return List<Integer> without duplicates
     */
    public static List<Integer> remoteWithStream(List<Integer> list) {
        return list.stream().distinct().toList();
    }

    /**
     * Remove duplicates from a list using a hashset
     * @param list The list to remove duplicates from
     */
    public static void removeWithHashSetInPlace(List<Integer> list) {
        Set<Integer> seen = new HashSet<>();

        list.removeIf(num -> !seen.add(num));
    }

    /**
     * Remove duplicates from a list using two pointers
     * @param list The list to remove duplicates from
     * @return List<Integer> without duplicates
     */
    public static List<Integer> remoteWithTwoPointers(List<Integer> list) {
        if (list == null || list.isEmpty()) {
            return new ArrayList<>();
        }

        List<Integer> sorted = new ArrayList<>(list);
        Collections.sort(sorted);

        int writeIndex = 1;

        for (int i = 1; i < sorted.size(); i++) {
            if (!sorted.get(i).equals(sorted.get(i - 1))) {
                sorted.set(writeIndex, sorted.get(i));

                writeIndex++;
            }
        }

        return sorted.subList(0, writeIndex);
    }

    /**
     * Remove duplicates from a list using nested loops
     * @param list The list to remove duplicates from
     */
    public static void removeWithNestedLoops(List<Integer> list) {
        for (int i = 0; i < list.size(); i++) {
            for (int j = i + 1; j < list.size(); j++) {
                if (list.get(i).equals(list.get(j))) {
                    list.remove(j);
                    j--;
                }
            }
        }
    }
}
