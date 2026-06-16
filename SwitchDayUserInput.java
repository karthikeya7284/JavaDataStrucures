import java.util.Scanner;

public class SwitchDayUserInput {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input two integers
        System.out.print("Enter A: ");
        int A = sc.nextInt();

        System.out.print("Enter B: ");
        int B = sc.nextInt();

        // Input operator
        System.out.print("Enter operator (<, >, <=, >=, ==, !=): ");
        String S = sc.next();

        boolean result;

        switch (S) {
            case "<":
                result = A < B;
                break;

            case ">":
                result = A > B;
                break;

            case "<=":
                result = A <= B;
                break;

            case ">=":
                result = A >= B;
                break;

            case "==":
                result = A == B;
                break;

            case "!=":
                result = A != B;
                break;

            default:
                System.out.println("Invalid operator!");
                return;
        }

        System.out.println("Result of " + A + " " + S + " " + B + " is: " + result);
    }
}
