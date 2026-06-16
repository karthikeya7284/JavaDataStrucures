package String;
    import java.util.Scanner;
    public class Whatsapp {


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter WhatsApp message:");
        String msg = sc.nextLine();

        // Total characters (including spaces)
        int totalChars = msg.length();

        // Split words (handle multiple spaces)
        String[] words = msg.trim().split("\\s+");

        int totalWords = words.length;
        String m = msg.toUpperCase();
       
        String longest = words[0];
        String shortest = words[0];

        for (String word : words) {
            if (word.length() > longest.length()) {
                longest = word;
            }
            if (word.length() < shortest.length()) {
                shortest = word;
            }
        }

        // Output
        System.out.println("Total words      : " + totalWords);
        System.out.println("Total characters: " + totalChars);
        System.out.println("Longest word    : " + longest);
        System.out.println("Shortest word   : " + shortest);
        System.out.println("capital letter  :"  + m);
    }
}
    

