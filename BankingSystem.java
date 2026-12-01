import java.util.Scanner;

public class BankingSystem {

    private static String accountName = "John";
    private static double balance = 1000.0;
    private static final String ACCOUNT_PIN = "1234";

    public static boolean deposit(double amount) {
        if (Double.isNaN(amount) || Double.isInfinite(amount) || amount <= 0) {
            System.out.println("Error: Deposit amount must be greater than 0.");
            return false;
        }
        balance += amount;
        System.out.printf("Deposit successful! New Balance: %.2f%n", balance);
        return true;
    }

    public static boolean withdraw(double amount) {
        if (Double.isNaN(amount) || Double.isInfinite(amount) || amount <= 0) {
            System.out.println("Error: Withdrawal amount must be greater than 0.");
            return false;
        }
        if (amount > balance) {
            System.out.println("Error: Insufficient balance.");
            return false;
        }
        balance -= amount;
        System.out.printf("Withdrawal successful! New Balance: %.2f%n", balance);
        return true;
    }

    public static void displayAccount() {
        System.out.println("Account Name: " + accountName);
        System.out.printf("Balance: %.2f%n", balance);
    }

    /**
     * Runs automated test cases to verify transaction logic and edge cases.
     */
    public static void runTests() {
        System.out.println("\n===== RUNNING AUTOMATED TESTS =====");
        double startingBalance = balance;

        System.out.println("Test 1 (Negative deposit -200): " + (!deposit(-200) ? "PASS" : "FAIL"));
        System.out.println("Test 2 (Negative withdrawal -500): " + (!withdraw(-500) ? "PASS" : "FAIL"));
        System.out.println("Test 3 (Overdraft withdrawal 5000): " + (!withdraw(5000) ? "PASS" : "FAIL"));
        System.out.println("Test 4 (Valid deposit 250): " + (deposit(250) ? "PASS" : "FAIL"));
        System.out.println("Test 5 (Valid withdrawal 100): " + (withdraw(100) ? "PASS" : "FAIL"));

        // Restore original balance after tests
        balance = startingBalance;
        System.out.printf("===== TESTS COMPLETE (Balance restored to %.2f) =====%n%n", balance);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter 4-digit PIN (default 1234): ");
        String enteredPin = scanner.nextLine().trim();
        if (!ACCOUNT_PIN.equals(enteredPin)) {
            System.out.println("Access denied: Invalid PIN.");
            scanner.close();
            return;
        }

        int choice = 0;

        do {
            System.out.println("\n===== BANKING SYSTEM =====");
            System.out.println("1. Display Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Run Test Cases");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Error: Please enter a valid number (1-5).");
                scanner.next();
                continue;
            }
            choice = scanner.nextInt();

            if (choice == 1) {
                displayAccount();
            } else if (choice == 2) {
                System.out.print("Enter amount: ");
                if (scanner.hasNextDouble()) {
                    double amount = scanner.nextDouble();
                    deposit(amount);
                } else {
                    System.out.println("Error: Invalid numeric amount.");
                    scanner.next();
                }
            } else if (choice == 3) {
                System.out.print("Enter amount: ");
                if (scanner.hasNextDouble()) {
                    double amount = scanner.nextDouble();
                    withdraw(amount);
                } else {
                    System.out.println("Error: Invalid numeric amount.");
                    scanner.next();
                }
            } else if (choice == 4) {
                runTests();
            } else if (choice == 5) {
                System.out.println("Thank you for banking!");
            } else {
                System.out.println("Invalid choice.");
            }
        } while (choice != 5);

        scanner.close();
    }
}