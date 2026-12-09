
public class MemoryCalculation {
    public static void main(String[] args) {

        int N = 10000;

        // Input array memory in bytes
        int arrayMemory = 4 * N;

        // Convert bytes into KB
        double arrayKB = arrayMemory / 1024.0;

        System.out.println("N = " + N);

        System.out.println("Input Array Memory: "
                + arrayMemory + " bytes");

        System.out.println("Input Array Memory: "
                + arrayKB + " KB");

        System.out.println("HashSet Auxiliary Space: O(N)");

        System.out.println("Total Space Complexity: O(N)");
    }
}
