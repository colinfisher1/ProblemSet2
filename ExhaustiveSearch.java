import java.util.Scanner;

public class ExhaustiveSearch {
    
    
    public static void generatePermutations(int n, int[] current, boolean[] used, int position) {
        
        // Base case: permutation complete
        if (position == n) {
            for (int i = 0; i < n; i++) {
                System.out.print(current[i] + " ");
            }
            System.out.println();
            return;
        }

        // Recursive case
        for (int i = 1; i <= n; i++) {
            if (!used[i]) {
                used[i] = true;
                current[position] = i;

                generatePermutations(n, current, used, position + 1);

                used[i] = false; 
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = scanner.nextInt();

        boolean[] used = new boolean[n + 1];   // tracks which numbers are used
        int[] current = new int[n];            // stores current permutation

        generatePermutations(n, current, used, 0);

        scanner.close();
    }

}
