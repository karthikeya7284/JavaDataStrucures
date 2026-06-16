import java.util.Scanner;

public class Linear {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String name = "Anits College";

        System.out.println("Enter character to search:");
        char target = sc.next().charAt(0);

        boolean found = false;

        for (int i = 0; i < name.length(); i++) {
            if (target == name.charAt(i)) {
                found = true;
                System.out.println("Found at index: " + i);
                break;
            }
        }

        if (!found) {
            System.out.println("Character not found");
        }
    }
}
