package task_14_d3_wfh;

import java.util.Arrays;

public class MergeArrays {
    public static void main(String[] args) {

        int[] a = {10, 20, 30, 50};
        int[] b = {15, 25, 35, 40};

        int n = a.length;
        int m = b.length;

        int[] arr = new int[n + m];

        for (int i = 0; i < n; i++) {
            arr[i] = a[i];
        }

        for (int i = 0; i < m; i++) {
            arr[n + i] = b[i];
        }

        Arrays.sort(arr);

        System.out.println(Arrays.toString(arr));
    }
}

// Time Complexity: O((N+M) log(N+M))
// Auxiliary Space: O(log(N+M)) 
