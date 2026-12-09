package task_12_d3_wfh;

import java.util.Arrays;

public class ProductExceptSelf {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4};

        int n = arr.length;
        long[] result = new long[n];

        for (int i = 0; i < n; i++) {

            long product = 1;

            for (int j = 0; j < n; j++) {
                if (i != j) {
                    product *= arr[j];
                }
            }

            result[i] = product;
        }

        System.out.println(Arrays.toString(result));
    }
}

// Time Complexity: O(N²)
// Auxiliary Space: O(1)

