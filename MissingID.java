package task_6_d3_wfh;
import java.util.Scanner;

public class MissingID {
    public static void main(String[] args) {

         Scanner sc = new Scanner(System.in);

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        int[] arr = new int[n - 1];

        System.out.println("Enter " + (n - 1) + " elements:");
        int sum = 0;

        for (int i = 0; i < n - 1; i++) {
            arr[i] = sc.nextInt();
            sum += arr[i];
        }

        for (int i = 1; i <= n; i++) {

            boolean found = false;

            for (int j = 0; j < arr.length; j++) {
                if (i == arr[j]) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Missing ID: " + i);
                break;
            }
        }
    }
}