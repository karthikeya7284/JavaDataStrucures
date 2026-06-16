import java.util.Scanner;

class Swiggy {
    public static void main(String[] args) {
       
        Scanner sc = new Scanner(System.in);
         System.out.println("Enter Swiggy Order ID:");
        String code = sc.nextLine();

        String[] arr = code.split("-");

        System.out.println("============ SWIGGY ORDER ID PARSER ============");

        // Validation
        if (arr.length != 3) {
            System.out.println("Order ID: " + code);
            System.out.println("Error : Invalid Order ID format");
            System.out.println("Reason: Order ID should have exactly 3 parts");
            return;
        }

        // Valid case
        System.out.println("Order ID : " + code);
        System.out.println("City     : " + arr[1]);
        System.out.println("Order No : " + arr[2]);
    }
}
