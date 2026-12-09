package task_15_d3_wfh;

public class TrappingRainwater {
    public static void main(String[] args) {

        int[] arr = {4, 2, 0, 3, 2, 5};

        int n = arr.length;
        int totalWater = 0;

        for (int i = 0; i < n; i++) {

            int leftMax = arr[i];
            int rightMax = arr[i];

            // Find maximum on left
            for (int j = 0; j <= i; j++) {
                leftMax = Math.max(leftMax, arr[j]);
            }

            // Find maximum on right
            for (int j = i; j < n; j++) {
                rightMax = Math.max(rightMax, arr[j]);
            }

            int water = Math.min(leftMax, rightMax) - arr[i];

            totalWater += water;
        }

        System.out.println("Trapped Water: " + totalWater + " Units");
    }
}

// Time Complexity: O(N²)
// Auxiliary Space: O(1)
