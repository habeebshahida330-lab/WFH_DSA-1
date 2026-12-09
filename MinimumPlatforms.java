package task_13_d3_wfh;

public class MinimumPlatforms {
    public static void main(String[] args) {

        int[] arrival = {900, 940, 950, 1100, 1500, 1800};
        int[] departure = {910, 1200, 1120, 1130, 1900, 2000};

        int n = arrival.length;
        int maxPlatforms = 0;

        for (int i = 0; i < n; i++) {

            int count = 0;

            for (int j = 0; j < n; j++) {

                if (arrival[j] <= arrival[i] &&
                    departure[j] >= arrival[i]) {
                    count++;
                }
            }

            if (count > maxPlatforms) {
                maxPlatforms = count;
            }
        }

        System.out.println("Minimum Platforms Required: " + maxPlatforms);
    }
}

// Time Complexity: O(N²)
// Auxiliary Space: O(1)