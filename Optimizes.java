import java.util.HashSet;
import java.util.Scanner;
public class Optimizes {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter size:");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter values:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        HashSet<Integer> set=new HashSet<>();
        System.out.println("Duplicates elements:");
        for(int i=0;i<n;i++){
             if (set.contains(arr[i])) {
                System.out.print(arr[i] + " ");
            } else {
                set.add(arr[i]);
            }
        }
    }
    
}
//time complexity=O(n)
//space complexity=O(n)
