import java.util.Random;
import java.util.Scanner;

public class numberGuessing {

	public static void main(String[] args) {
		 Random random = new Random();
	        Scanner scanner = new Scanner(System.in);

	        int randomNumber = random.nextInt(100) + 1; // Random number 1-100
	        int attempts = 5; // Limit number of guesses
	        int userGuess = 0;

	        System.out.println("NUMBER GUESSING GAME");
	        System.out.println("Guess a number between 1 and 100");
	        System.out.println("You have only " + attempts + " attempts!");

	        while (attempts > 0) {
	            System.out.print("\nEnter your guess: ");

	            // Handle invalid input using try-catch
	            try {
	                userGuess = Integer.parseInt(scanner.nextLine());
	            } catch (NumberFormatException e) {
	                System.out.println("Invalid input! Please enter a number.");
	                continue; // skip and ask again
	            }
	            // Check if guess is correct
	            if (userGuess == randomNumber) {
	                System.out.println(" Correct! You guessed the number!");
	                break;
	            } 
	            else if (userGuess > randomNumber) {
	                System.out.println("Too high! Try again.");
	            } 
	            else {
	                System.out.println("Too low! Try again.");
	            }

	            attempts--; // reduce attempts after each guess
	            System.out.println("Attempts left: " + attempts);
	        }

	        // If user fails to guess
	        if (attempts == 0) {
	            System.out.println("\n❌ Game Over!");
	            System.out.println("The correct number was: " + randomNumber);
	        }
	        scanner.close();
	        
	}

}
