import java.util.Random;
import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int minRange = 1;
        int maxRange = 100;
        int maxAttempts = 7;
        int roundsWon = 0;
        boolean playAgain = true;
        System.out.println("=== Welcome to the Number Guessing Game! ===");
        while (playAgain) {
            int targetNumber = random.nextInt(maxRange - minRange + 1) + minRange;
            int attemptsTaken = 0;
            boolean isCorrect = false;
            System.out.println("\nI have generated a number between " + minRange + " and " + maxRange + ".");
            System.out.println("You have " + maxAttempts + " attempts to guess it.");
            while (attemptsTaken < maxAttempts) {
                System.out.print("Enter your guess: ");
                if (!scanner.hasNextInt()) {
                    System.out.println("Invalid input. Please enter a number.");
                    scanner.next(); 
                    continue;
                }
                
                int userGuess = scanner.nextInt();
                attemptsTaken++;
                
                if (userGuess == targetNumber) {
                    System.out.println("Congratulations! You guessed the number " + targetNumber + " in " + attemptsTaken + " attempts.");
                    isCorrect = true;
                    roundsWon++;
                    break;
                } else if (userGuess < targetNumber) {
                    System.out.println("Too low!");
                } else {
                    System.out.println("Too high!");
                }
                
                System.out.println("Attempts remaining: " + (maxAttempts - attemptsTaken));
            }
            
            if (!isCorrect) {
                System.out.println("Sorry, you've run out of attempts. The number was: " + targetNumber);
            }
            System.out.print("\nDo you want to play another round? (yes/no): ");
            String response = scanner.next().toLowerCase();
            playAgain = response.equals("yes") || response.equals("y");
        }
        
        System.out.println("\n=== Game Over ===");
        System.out.println("Total Rounds Won: " + roundsWon);
        
        scanner.close();
    }
}