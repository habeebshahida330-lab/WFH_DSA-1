package task_7_d3_wfh;
import java.util.Scanner;

public class MajorityVote {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        boolean found=false;

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int count=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(arr[i]==arr[j]){
                    count++;
                }

            }
            if(count>n/2){
                System.out.println("Majority voting:"+arr[i]);
                found=true;
                break;
            }
        }
        if(!found){
            System.out.println(" No Majority Vote ");
        }
    
        


    }
}
