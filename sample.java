public class sample {
    public static void main(String[] args) {

        int arr[] = {4, 6, 8, 1, 3, 9, 2, 0};

        for (int i = 0; i < arr.length - 1; i++) {
            int m = i; // index of minimum element

            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[m]) {
                    m = j; // store index, not value
                }
            }

            // swap
            int temp = arr[m];
            arr[m] = arr[i];
            arr[i] = temp;
        }
        for (int x : arr) {
            System.out.print(x + " ");
        }
    }
}
