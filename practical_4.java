import java.util.Scanner;

// Custom Checked Exception
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

// Account Class
class Account {

    // Private data members (Encapsulation)
    private int accountNumber;
    private double balance;

    // Static data member
    static int userCount = 0;

    // Static block
    static {
        System.out.println("ATM System Started...");
    }

    // Constructor
    Account(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Deposit method
    void deposit(double amount) {

        // Unchecked Exception
        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Amount cannot be negative or zero."
            );
        }

        balance = balance + amount;

        System.out.println(
            "Amount Deposited: Rs. " + amount
        );
    }

    // Withdraw method
    void withdraw(double amount)
            throws InsufficientBalanceException {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Invalid withdrawal amount."
            );
        }

        if (amount > balance) {
            throw new InsufficientBalanceException(
                "Insufficient Balance!"
            );
        }

        balance = balance - amount;

        System.out.println(
            "Amount Withdrawn: Rs. " + amount
        );
    }

    // Balance inquiry method
    void checkBalance() {
        System.out.println(
            "Current Balance: Rs. " + balance
        );
    }

    // Static method
    static void displayUserCount() {
        System.out.println(
            "Number of ATM Users: " + userCount
        );
    }
}

// Main Class
public class practical_4{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Creating Account object
        Account acc = new Account(101, 5000);

        // Counting ATM users
        Account.userCount++;

        int choice;

        do {

            System.out.println("\n--- ATM MENU ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            try {

                switch (choice) {

                    case 1:
                        System.out.print(
                            "Enter amount to deposit: "
                        );

                        double depositAmount = sc.nextDouble();

                        acc.deposit(depositAmount);
                        break;

                    case 2:
                        System.out.print(
                            "Enter amount to withdraw: "
                        );

                        double withdrawAmount = sc.nextDouble();

                        acc.withdraw(withdrawAmount);
                        break;

                    case 3:
                        acc.checkBalance();
                        break;

                    case 4:
                        System.out.println(
                            "Thank you for using ATM!"
                        );
                        break;

                    default:
                        System.out.println(
                            "Invalid choice!"
                        );
                }

            }
            catch (InsufficientBalanceException e) {

                System.out.println(
                    "Error: " + e.getMessage()
                );

            }
            catch (IllegalArgumentException e) {

                System.out.println(
                    "Error: " + e.getMessage()
                );
            }

        } while (choice != 4);

        // Calling static method
        Account.displayUserCount();

        sc.close();
    }
}
