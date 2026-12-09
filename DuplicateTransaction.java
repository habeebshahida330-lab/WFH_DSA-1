import java.util.Scanner;

class DuplicateTransaction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = sc.nextInt();
        int[] a = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("unique elements:");

        for (int i = 0; i < n; i++) {
            boolean found = false;

            for (int j = 0; j < i; j++) {
                if (a[i] == a[j]) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.print(a[i] + " ");
            }

            
            
        }

        sc.close();
    }
}
//time complexity=O(n²)
//space complexity=O(1)