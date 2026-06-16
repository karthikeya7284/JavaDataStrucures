public class Remdup {
    public static void main(String[] args) {

        int[] arr = {12, 3, 4, 5, 6};
        boolean found = false;

        System.out.println("Duplicate elements:");

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    System.out.println(arr[i]);
                    found = true;
                    break; // stop checking same element again
                }
            }
        }

        if (!found) {
            System.out.println("No duplicates found");
        }
    }
}
