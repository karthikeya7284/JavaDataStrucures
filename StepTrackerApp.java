import java.util.Scanner;

public class StepTrackerApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Get user input
        System.out.print("Enter your daily step goal: ");
        int goal = scanner.nextInt();

        System.out.print("Enter the number of steps you took today: ");
        int steps = scanner.nextInt();

        // Provide feedback
        if (steps < goal) {
            int remaining = goal - steps;
            System.out.println("You've taken " + steps + " steps. You need " + remaining + " more to reach your goal! 💪 Keep pushing!");
        } else if (steps == goal) {
            System.out.println("You've hit exactly " + goal + " steps! Great job! 🎯 Keep it up!");
        } else {
            System.out.println("Wow, you've crushed it! 🎉 " + steps + " steps is beyond your goal of " + goal + "! Keep motivating others!");
        }

        scanner.close();
    }
}