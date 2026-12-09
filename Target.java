package task_2_d3_wfh;

import java.util.Scanner;

public class Target {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = sc.nextInt();
        int[] a = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.println("Enter target:");
        int target=sc.nextInt();

        boolean found=false;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(a[i]+a[j]==target){
                    System.out.println("Pair: " + a[i] + ", " + a[j]);
                    found=true;
                    break;

                }
            }
            if(found){
                continue;
            }
        }
        if(!found){
            System.out.println("Pair not found");
        }

    }
    
}
//time complexity=O(n²)
//space complexity=O(1)