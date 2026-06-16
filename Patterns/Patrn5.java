
    public class Patrn5 {
    public static void main(String[] args) {
        int n = 4;

        for(int i = 1; i <= n; i++) {

            // spaces
            for(int s = 1; s <= n - i; s++) {
                System.out.print(" ");
            }

            // stars
            for(int j = 1; j <= i; j++) {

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

