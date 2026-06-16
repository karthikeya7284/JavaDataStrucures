public class Evenrecur {

    // recursive method to check even or odd
    static boolean isEven(int n) {

        // handle negative numbers
        if (n < 0)
            return isEven(-n);

        // base cases
        if (n == 0)
            return true;
        if (n == 1)
            return false;

        // recursive call
        return isEven(n - 2);
    }

    public static void main(String[] args) {

        int[] arr = {12, 7, 9, 4, 18, 21};

        for (int num : arr) {
            if (isEven(num))
                System.out.println(num + " is Even");
            else
                System.out.println(num + " is Odd");
        }
    }
}
