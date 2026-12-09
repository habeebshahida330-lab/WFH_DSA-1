package task_12_d3_wfh;

import java.util.Arrays;

public class OptimizesProductExceptSelf {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4};

        int n = arr.length;
        long[] result = new long[n];

        long prefix = 1;

        // Store prefix products
        for (int i = 0; i < n; i++) {
            result[i] = prefix;
            prefix *= arr[i];
        }

        long suffix = 1;

        // Multiply by suffix products
        for (int i = n - 1; i >= 0; i--) {
            result[i] *= suffix;
            suffix *= arr[i];
        }

        System.out.println(Arrays.toString(result));
    }
}

// Time Complexity: O(N)
// Auxiliary Space: O(1)
