import java.util.*;

public class Test {

    // Kadane's Algorithm (for k = 0 case)
    public static int kadane(int[] arr) {
        int maxSum = arr[0];
        int currentSum = arr[0];

        for (int i = 1; i < arr.length; i++) {
            // Either extend subarray or start new
            currentSum = Math.max(arr[i], currentSum + arr[i]);

            // Update global maximum
            maxSum = Math.max(maxSum, currentSum);
        }

        return maxSum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();  // size of array
        int k = sc.nextInt();  // number of swaps

        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        // Case 1: No swaps allowed
        if (k == 0) {
            System.out.println(kadane(a));
            return;
        }

        // Case 2: Swaps allowed (k > 0)
        int sum = 0;
        int maxElement = Integer.MIN_VALUE;

        for (int x : a) {
            if (x > 0) sum += x;
            maxElement = Math.max(maxElement, x);
        }

        // If all numbers are negative
        if (sum == 0) {
            System.out.println(maxElement);
        } else {
            System.out.println(sum);
        }

        sc.close();
    }
}