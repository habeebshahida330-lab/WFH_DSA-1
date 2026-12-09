package task_3_d3_wfh;

import java.util.Scanner;

public class OptimizesSecondLargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter N:");
        int N = sc.nextInt();

        int[] arr = new int[N];
        
        

        System.out.println("Enter values:");

        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        int first=Integer.MIN_VALUE;
        int second=Integer.MIN_VALUE;
        for(int i=0;i<N;i++){
            if(arr[i]>first){
                second=first;
                first=arr[i];
            }else if(arr[i]>second && arr[i]!=first){
                second=arr[i];
            }

        }
        if(second==Integer.MIN_VALUE){
            System.out.println("no  second largest element ");
        }else{
            System.out.println("second Largest:"+second);
        }

    }
    
}
//time complexity=O(n)
//space complexity=O(1)
