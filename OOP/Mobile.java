import java.util.Scanner;

class Mobile {

    public static void Srav(int size) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[size];

        System.out.println("Enter " + size + " elements:");

        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Elements are:");
        for (int i = 0; i < size; i++) {
            System.out.println(arr[i]);
        }
    }

    public static void main(String[] args) {
        Srav(5);
        Srav(3);
    }
}