package task_3_d3_wfh;
import java.util.Scanner;

public class SecondHighest{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter N:");
        int N = sc.nextInt();

        int[] arr = new int[N];
        
        

        System.out.println("Enter values:");

        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j <  arr.length - 1 - i; j++) {

                if ( arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                     arr[j] =  arr[j + 1];
                     arr[j + 1] = temp;
                }
            }
        }

        int highest =  arr[ arr.length - 1];
        int secondHighest = -1;

        for (int i =  arr.length - 2; i >= 0; i--) {
            if ( arr[i] < highest) {
                secondHighest =  arr[i];
                break;
            }
        }

        if (secondHighest == -1) {
            System.out.println("Second highest salary does not exist");
        } else {
            System.out.println("Second Highest Salary: " + secondHighest);
        }

    }
}

//Time complexity=	O(N²)	
//space complexity=O(1)