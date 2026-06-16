public class pattern {
    public static void main(String[] args) {

        int n = 5;   // number of rows

        for (int i = 1; i <= n; i++) {        // outer loop → rows
            for (int j = 1; j <= i; j++) {    // inner loop → columns
                System.out.print("*");
            }
            System.out.println();  // move to next line
        }
    }
}
