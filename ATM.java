import java.util.Scanner;


public class ATM {

  

  
    static class BankAccount {
        // A private field to store the account balance.
        private double balance;

        /**
         * The constructor for the BankAccount class.
         * Initializes the account with a starting balance.
         * @param initialBalance The initial balance to set.
         */
        public BankAccount(double initialBalance) {
            this.balance = initialBalance;
        }

        /**
         * Retrieves the current balance of the account.
         * @return The current balance.
         */
        public double getBalance() {
            return balance;
        }

        /**
         * Deposits a specified amount into the account.
         * Validates that the deposit amount is positive.
         * @param amount The amount to be deposited.
         */
        public void deposit(double amount) {
            if (amount > 0) {
                balance += amount;
                System.out.println("Deposit successful. Your new balance is: $" + String.format("%.2f", balance));
            } else {
                System.out.println("Invalid deposit amount. Please enter a positive number.");
            }
        }

        /**
         * Withdraws a specified amount from the account.
         * Validates that the amount is positive and that there is a sufficient balance.
         * @param amount The amount to be withdrawn.
         */
        public void withdraw(double amount) {
            if (amount <= 0) {
                System.out.println("Invalid withdrawal amount. Please enter a positive number.");
            } else if (amount > balance) {
                System.out.println("Insufficient balance. Withdrawal failed.");
            } else {
                balance -= amount;
                System.out.println("Withdrawal successful. Your new balance is: $" + String.format("%.2f", balance));
            }
        }
    }

    // --- The ATM Class Starts Here ---

    private BankAccount account;
    private Scanner scanner;
    // The fixed PIN for validation.
    private final String correctPin = "1234";
    // The maximum number of PIN attempts allowed.
    private final int maxPinAttempts = 3;

    /**
     * The constructor for the ATM class.
     * It connects the ATM object to a specific BankAccount instance.
     * @param account The BankAccount object to operate on.
     */
    public ATM(BankAccount account) {
        this.account = account;
        this.scanner = new Scanner(System.in);
    }

    /**
     * Starts the ATM interface and runs the main loop for transactions.
     */
    public void start() {
        while (true) {
            // Display the main menu to the user.
            System.out.println("\n--- Welcome to the ATM ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            // Read the user's choice.
            String choiceInput = scanner.nextLine();
            
            // Validate that the input is a single digit from 1-4.
            if (choiceInput.length() != 1 || !Character.isDigit(choiceInput.charAt(0))) {
                System.out.println("Invalid choice. Please enter a number from 1 to 4.");
                continue;
            }

            int choice = Integer.parseInt(choiceInput);

            // Require PIN validation for all transaction options.
            if (choice >= 1 && choice <= 3) {
                if (!validatePin()) {
                    System.out.println("\nToo many incorrect PIN attempts. Exiting...");
                    scanner.close();
                    return; // Exit the program.
                }
            }

            // Process the user's choice using a switch statement.
            switch (choice) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    withdraw();
                    break;
                case 4:
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    scanner.close();
                    return; // Exit the program.
                default:
                    System.out.println("Invalid choice. Please enter a number from 1 to 4.");
            }
        }
    }

    /**
     * A helper method for PIN validation.
     * @return true if the entered PIN is correct, false otherwise.
     */
    private boolean validatePin() {
        int attempts = 0;
        while (attempts < maxPinAttempts) {
            System.out.print("Enter your 4-digit PIN: ");
            String enteredPin = scanner.nextLine();
            if (enteredPin.equals(correctPin)) {
                return true;
            } else {
                attempts++;
                System.out.println("Incorrect PIN. You have " + (maxPinAttempts - attempts) + " attempt(s) left.");
            }
        }
        return false;
    }

    /**
     * Displays the current balance by calling the getBalance() method on the account.
     */
    private void checkBalance() {
        System.out.println("Your current balance is: $" + String.format("%.2f", account.getBalance()));
    }

    /**
     * Prompts for a deposit amount and performs the deposit transaction.
     */
    private void deposit() {
        System.out.print("Enter the amount to deposit: $");
        try {
            double amount = scanner.nextDouble();
            account.deposit(amount);
        } catch (java.util.InputMismatchException e) {
            System.out.println("Invalid input. Please enter a valid number.");
        } finally {
            // Consume the newline character left in the buffer.
            scanner.nextLine();
        }
    }

    /**
     * Prompts for a withdrawal amount and performs the withdrawal transaction.
     */
    private void withdraw() {
        System.out.print("Enter the amount to withdraw: $");
        try {
            double amount = scanner.nextDouble();
            account.withdraw(amount);
        } catch (java.util.InputMismatchException e) {
            System.out.println("Invalid input. Please enter a valid number.");
        } finally {
            // Consume the newline character.
            scanner.nextLine();
        }
    }

    /**
     * The main method is the entry point of the program.
     */
    public static void main(String[] args) {
        // Create an initial BankAccount object.
        BankAccount userAccount = new BankAccount(1000.00); 

        // Create an ATM object connected to the account.
        ATM atm = new ATM(userAccount);

        // Start the ATM application.
        atm.start();
    }
}
