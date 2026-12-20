import java.util.Scanner;

public class Main {

    // 1. Factorial using a loop (Iterative)
    static long factorialLoop(int n) {
        long result = 1L;
        for (int i = 1; i <= n; i++) {
            result = result * i;
        }
        return result;
    }

    // 2. Factorial calling itself (Recursive)
    static long factorialRecursive(int n) {
        if (n <= 1) {
            return 1L;
        }
        return n * factorialRecursive(n - 1);
    }

    // 3. Linear Search: check items one by one
    static int linearSearch(int[] numbers, int target) {
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== GNCIPL Week 1: Algorithm Performance Analyzer ===");
        System.out.print("Enter a number for factorial (e.g., 5): ");
        int n = sc.nextInt();

        long start1 = System.nanoTime();
        long ansLoop = factorialLoop(n);
        long timeLoop = System.nanoTime() - start1;

        long start2 = System.nanoTime();
        long ansRec = factorialRecursive(n);
        long timeRec = System.nanoTime() - start2;

        System.out.println("\nFactorial (Loop): " + ansLoop + " | Time: " + timeLoop + " ns");
        System.out.println("Factorial (Recursive): " + ansRec + " | Time: " + timeRec + " ns");

        int[] sample = { 12, 25, 37, 48, 60, 75, 90 };
        System.out.print("\nEnter a number to search in {12, 25, 37, 48, 60, 75, 90}: ");
        int target = sc.nextInt();

        long start3 = System.nanoTime();
        int index = linearSearch(sample, target);
        long timeSearch = System.nanoTime() - start3;

        if (index != -1) {
            System.out.println("Found at index " + index + " | Time: " + timeSearch + " ns");
        } else {
            System.out.println("Not found | Time: " + timeSearch + " ns");
        }

        System.out.println("\n--- Quick Complexity Cheat Sheet ---");
        System.out.println("Factorial Loop:      Time O(n), Space O(1)");
        System.out.println("Factorial Recursive: Time O(n), Space O(n) [call stack]");
        System.out.println("Linear Search:       Time O(n), Space O(1)");

        sc.close();
    }
}