
import java.util.Scanner;

public class DigitalRoot {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of test cases: ");
        int t = sc.nextInt();   // number of test cases

        while (t-- > 0) {
            System.out.print("Enter number: ");
            int num = sc.nextInt();

            int original = num;
            int sum;

            while (num > 9) {
                sum = 0;
                while (num > 0) {
                    sum += num % 10;
                    num /= 10;
                }
                num = sum;
            }

            System.out.println("Digital Root of " + original + " = " + num);
        }
    }
}

    
}
