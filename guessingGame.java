import java.util.Random;
import java.util.Scanner;

public class GuessingGame {
    private static final int MAX_ATTEMPTS = 10;
    private static final int MAX_NUMBER = 100;
    private static final int MAX_SCORE = 1000;
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean playAgain = true;
        int totalGames = 0;
        int totalWins = 0;
        
        System.out.println("🎮 Welcome to the Enhanced Guessing Game! 🎮");
        System.out.println("I'm thinking of a number between 1 and " + MAX_NUMBER + ".");
        
        while (playAgain) {
            totalGames++;
            playGame(scanner);
            
            System.out.print("\nWould you like to play again? (yes/no): ");
            String playAgainInput = scanner.next().toLowerCase();
            playAgain = playAgainInput.startsWith("y");
            
            if (playAgain) {
                System.out.println("\nGreat! Starting a new game...\n");
            } else {
                System.out.println("\nThanks for playing! Your stats:");
                System.out.println("Games played: " + totalGames);
                System.out.println("Games won: " + totalWins);
                if (totalGames > 0) {
                    System.out.printf("Win rate: %.1f%%\n", (totalWins * 100.0) / totalGames);
                }
                System.out.println("\nGoodbye! 👋");
            }
        }
        
        scanner.close();
    }
    
    private static void playGame(Scanner scanner) {
        Random random = new Random();
        int numberToGuess = random.nextInt(MAX_NUMBER) + 1;
        int attempts = 0;
        int score = MAX_SCORE;
        boolean hasWon = false;
        
        System.out.println("\nNew game started! You have " + MAX_ATTEMPTS + " attempts.");
        
        while (attempts < MAX_ATTEMPTS && !hasWon) {
            System.out.print("\nAttempt #" + (attempts + 1) + ". Enter your guess: ");
            
            try {
                int guess = scanner.nextInt();
                attempts++;
                
                if (guess < 1 || guess > MAX_NUMBER) {
                    System.out.println("Please enter a number between 1 and " + MAX_NUMBER + ".");
                    continue;
                }
                
                if (guess == numberToGuess) {
                    hasWon = true;
                    score = calculateScore(attempts, score);
                    System.out.println("\n🎉 Congratulations! You've guessed the number " + numberToGuess + "! 🎉");
                    System.out.println("You took " + attempts + " attempts.");
                    System.out.println("Your score: " + score + " points!");
                } else {
                    int difference = Math.abs(guess - numberToGuess);
                    String hint = guess < numberToGuess ? "higher" : "lower";
                    String feedback = "";
                    
                    if (difference > 30) {
                        feedback = "Way too " + hint + "!";
                    } else if (difference > 15) {
                        feedback = "Too " + hint + "!";
                    } else if (difference > 5) {
                        feedback = "A bit " + hint + "...";
                    } else {
                        feedback = "Very close! Just a little " + hint + "...";
                    }
                    
                    System.out.println(feedback);
                    System.out.println("Attempts left: " + (MAX_ATTEMPTS - attempts));
                }
            } catch (java.util.InputMismatchException e) {
                System.out.println("Please enter a valid number!");
                scanner.next(); // Clear the invalid input
            }
        }
        
        if (!hasWon) {
            System.out.println("\nGame over! The number was: " + numberToGuess);
            System.out.println("Better luck next time!");
        }
    }
    
    private static int calculateScore(int attempts, int maxScore) {
        // Decrease score based on number of attempts used
        int penalty = (attempts - 1) * 100;
        return Math.max(0, maxScore - penalty);
    }
}
