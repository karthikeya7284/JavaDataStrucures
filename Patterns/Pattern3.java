public class Pattern3 {
    public static void main(String[] args) {
        int n = 4;

        for(int i = 1; i <= n; i++) {        // rows
            for(int j = 1; j <= n; j++) {    // columns

                if(i == 1 || i == n || j == 1 || j == i) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }

            }
            System.out.println();
        }
    }
}