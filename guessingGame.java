import java.util.Random;
import java.util.Scanner; // Import the Scanner class

/**
 * This class demonstrates how to get user input
 * and combine it with a random number generator.
 */
public class GuessingGameSetup {

    /**
     * The main method to run the program.
     */
    public static void main(String[] args) {
        // Create an instance of the Random class to generate the number.
        Random random = new Random();
        int randomNumber = random.nextInt(100) + 1;

        // Create an instance of the Scanner class to read user input.
        // It's a good practice to create this once at the beginning of the program.
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter their guess.
        System.out.println("I've generated a number between 1 and 100.");
        System.out.print("Enter your guess: ");

        // Read the integer input from the user.
        int userGuess = scanner.nextInt();

        // For now, let's just print the user's guess and the random number
        // to verify that everything is working.
        System.out.println("Your guess was: " + userGuess);
        System.out.println("The random number was: " + randomNumber);

        // It's a good practice to close the scanner when you're done with it
        // to release system resources.
        scanner.close();
    }
}
public class GuessingGame {

    /**
     * The main method is where the program execution begins.
     *
     * @param args Command-line arguments (not used).
     */
    public static void main(String[] args) {
        // Create an instance of the Random class to generate a number.
        Random random = new Random();

        // Create an instance of the Scanner class to get user input.
        Scanner scanner = new Scanner(System.in);

        // Generate a random integer between 1 and 100 (inclusive).
        int randomNumber = random.nextInt(100) + 1;

        // Prompt the user for their guess.
        System.out.println("I've generated a number between 1 and 100.");
        System.out.print("Enter your guess: ");

        // Read the user's integer input.
        int userGuess = scanner.nextInt();

        // --- NEW LOGIC: Compare the guess with the random number ---

        // Check if the user's guess matches the random number.
        if (userGuess == randomNumber) {
            System.out.println("Congratulations! Your guess is correct!");
        } 
        // If the guess is not correct, check if it is too high.
        else if (userGuess > randomNumber) {
            System.out.println("Too high! Try again.");
        } 
        // If it's not correct and not too high, it must be too low.
        else {
            System.out.println("Too low! Try again.");
        }

        // --- END OF NEW LOGIC ---

        // Note: For now, the program will end after one guess.
        // We will add a loop in the next step to allow multiple guesses.

        // Close the scanner to release resources.
        scanner.close();
    }
}
