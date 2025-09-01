import java.util.Scanner;

/**
 * This program acts as a student grade calculator. It takes marks for multiple subjects,
 * calculates the total marks and average percentage, and then assigns a grade.
 */
public class StudentGradeCalculator {

    public static void main(String[] args) {
        // Create a single instance of the Scanner class to get user input from the console.
        Scanner scanner = new Scanner(System.in);

        // --- 1. Input: Get the number of subjects and marks for each. ---
        
        System.out.println("--- Student Grade Calculator ---");
        System.out.print("Enter the number of subjects: ");

        int numSubjects;
        // Use a try-catch block to handle invalid input (e.g., if the user enters a word instead of a number).
        try {
            numSubjects = scanner.nextInt();
            // Consume the newline character left in the buffer by nextInt().
            scanner.nextLine();
        } catch (java.util.InputMismatchException e) {
            System.out.println("Invalid input. Please enter a valid number of subjects.");
            scanner.close(); // Close the scanner and exit the program.
            return;
        }

        // Variable to accumulate the total marks.
        int totalMarks = 0;

        // Use a loop to iterate through each subject.
        for (int i = 1; i <= numSubjects; i++) {
            System.out.print("Enter marks obtained in Subject " + i + " (out of 100): ");
            int marks;
            try {
                marks = scanner.nextInt();
            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid input. Please enter a valid number for marks.");
                scanner.close();
                return;
            }

            // Validate that the marks are within a valid range (0-100).
            if (marks < 0 || marks > 100) {
                System.out.println("Invalid marks. Marks should be between 0 and 100. Please restart the program.");
                scanner.close();
                return;
            }

            // Add the marks of the current subject to the total.
            totalMarks += marks;
        }

        // --- 2. Calculate Total and Average Percentage. ---

        // Cast totalMarks to a double to perform floating-point division
        // and get an accurate average percentage.
        double averagePercentage = (double) totalMarks / numSubjects;

        // --- 3. Grade Calculation. ---
        
        char grade;
        if (averagePercentage >= 90) {
            grade = 'A';
        } else if (averagePercentage >= 80) {
            grade = 'B';
        } else if (averagePercentage >= 70) {
            grade = 'C';
        } else if (averagePercentage >= 60) {
            grade = 'D';
        } else {
            grade = 'F';
        }

        // --- 4. Display Results. ---
        
        System.out.println("\n--- Results ---");
        System.out.println("Total Marks: " + totalMarks);
        System.out.printf("Average Percentage: %.2f%%\n", averagePercentage); // Use printf for formatted output.
        System.out.println("Grade: " + grade);

        // Close the scanner to free up system resources.
        scanner.close();
    }
}
