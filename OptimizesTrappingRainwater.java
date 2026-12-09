package task_15_d3_wfh;

public class OptimizesTrappingRainwater {
    public static void main(String[] args) {

        int[] arr = {4, 2, 0, 3, 2, 5};

        int left = 0;
        int right = arr.length - 1;

        int leftMax = 0;
        int rightMax = 0;

        int totalWater = 0;

        while (left < right) {

            if (arr[left] <= arr[right]) {

                if (arr[left] >= leftMax) {
                    leftMax = arr[left];
                } else {
                    totalWater += leftMax - arr[left];
                }

                left++;

            } else {

                if (arr[right] >= rightMax) {
                    rightMax = arr[right];
                } else {
                    totalWater += rightMax - arr[right];
                }

                right--;
            }
        }

        System.out.println("Trapped Water: " + totalWater + " Units");
    }
}

// Time Complexity: O(N)
// Auxiliary Space: O(1)
