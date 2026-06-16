import java.util.Scanner;

public class Linearmethod {

    // Method to search character in string
    static void searchChar(String name, char target) {

        boolean found = false;

        for (int i = 0; i < name.length(); i++) {
            if (name.charAt(i) == target) {
                System.out.println("Found at index: " + i);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Character not found");
        }c
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in); 

        String name = "Anits College";

        System.out.println("Enter character to search:");
        char target = sc.next().charAt(0); 

        // Method call
        searchChar(name, target);
    }
}
