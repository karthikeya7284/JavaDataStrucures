// import java.util.Arrays;
// import java.util.Scanner;
import java.util.*;
public class TestArr {

    static int binarySearch(int[] arr, int x) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] == x) {
                return mid + 1; // position (1-based)
            } 
            else if (arr[mid] < x) {
                low = mid + 1;
            } 
            else {
                high = mid - 1;
            }
        }
        return -1; // not found
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1st line: input N
        int N = sc.nextInt();

        int[] arr = new int[N];

        // 2nd line: input N elements
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }

        // IMPORTANT: sort array for binary search
        Arrays.sort(arr);

        // 3rd line: input x
        int x = sc.nextInt();

        // Call binary search
        int result = binarySearch(arr, x);

        // Output result
        System.out.println(result);
    }
}
