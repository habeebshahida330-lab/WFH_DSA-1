package task_11_d3_wfh;

import java.util.*;

public class OptimizesSlidingWindow {
    public static void main(String[] args) {

        int[] arr = {10, 20, 15, 30, 25, 40, 35};
        int k = 3;

        int n = arr.length;
        int[] result = new int[n - k + 1];

        Deque<Integer> dq = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {

            // Remove expired indices
            while (!dq.isEmpty() && dq.peekFirst() <= i - k) {
                dq.pollFirst();
            }

            // Remove smaller elements from the back
            while (!dq.isEmpty() && arr[dq.peekLast()] <= arr[i]) {
                dq.pollLast();
            }

            dq.offerLast(i);

            // Store maximum after first complete window
            if (i >= k - 1) {
                result[i - k + 1] = arr[dq.peekFirst()];
            }
        }

        System.out.println(Arrays.toString(result));
    }
}

// Time Complexity: O(N)
// Auxiliary Space: O(K) 

