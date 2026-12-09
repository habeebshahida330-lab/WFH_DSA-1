package task_2_d3_wfh;
import java.util.HashSet;
import java.util.Scanner;

public class OptimizesTarget {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = sc.nextInt();
        int[] a = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        HashSet<Integer> set=new HashSet<>();
        System.out.println("Enter target:");
        int target=sc.nextInt();
        for(int i=0;i<n;i++){
             int complement = target - a[i];

            if (set.contains(complement)) {

                System.out.println(complement + " + "
                        + a[i] + " = " + target);
            } else {

                set.add(a[i]);
        }

        
    }
}

}
//TIME COMPLEXITY=O(n)
//space complexity=O(n)
