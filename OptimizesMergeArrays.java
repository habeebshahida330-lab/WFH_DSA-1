package task_14_d3_wfh;

import java.util.Arrays;

public class OptimizesMergeArrays {
    public static void main(String[] args) {

        int[] a = {10, 20, 30, 50};
        int[] b = {15, 25, 35, 40};

        int n = a.length;
        int m = b.length;

        int[] result = new int[n + m];

        int i = 0, j = 0, k = 0;

        // Compare both arrays
        while (i < n && j < m) {

            if (a[i] < b[j]) {
                result[k++] = a[i++];
            } else {
                result[k++] = b[j++];
            }
        }

        // Copy remaining elements of A
        while (i < n) {
            result[k++] = a[i++];
        }

        // Copy remaining elements of B
        while (j < m) {
            result[k++] = b[j++];
        }

        System.out.println(Arrays.toString(result));
    }
}

// Time Complexity: O(N+M)
// Auxiliary Space: O(1)
