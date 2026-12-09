package task_9_d3_wfh;

import java.util.*;

public class OptimizesConsecutiveDays {
    public static void main(String[] args) {

        int[] arr = {100, 4, 200, 1, 3, 2, 5};

        HashSet<Integer> set = new HashSet<>();

        for (int num : arr) {
            set.add(num);
        }

        int maxLength = 0;
        int start = 0;

        for (int num : set) {

            if (!set.contains(num - 1)) {

                int current = num;
                int length = 1;

                while (set.contains(current + 1)) {
                    current++;
                    length++;
                }

                if (length > maxLength) {
                    maxLength = length;
                    start = num;
                }
            }
        }

        System.out.println("Longest Consecutive Sequence:");

        for (int i = 0; i < maxLength; i++) {
            System.out.print((start + i) + " ");
        }

        System.out.println("\nLength: " + maxLength);
    }
}
