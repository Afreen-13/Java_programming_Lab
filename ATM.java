
import java.util.Scanner;

class InsufficientBalanceException extends Exception {
    InsufficientBalanceException(String message) {
        super(message);
    }
}

class Account {
    private int accountNo;
    private String name;
    private double balance;

    static int count = 0;

    static {
        System.out.println("ATM Started");
    }

    Account(int accountNo, String name) {
        this.accountNo = accountNo;
        this.name = name;
        balance = 0;
    }

    void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid amount");
        }

        balance = balance + amount;
        count++;
        System.out.println("Amount Deposited Successfully");
    }

    void withdraw(double amount) throws InsufficientBalanceException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid amount");
        }

        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient Balance");
        }

        balance = balance - amount;
        count++;
        System.out.println("Amount Withdrawn Successfully");
    }

    void showBalance() {
        System.out.println("Balance = " + balance);
        count++;
    }

    static void showCount() {
        System.out.println("Total Transactions = " + count);
    }
} // Account class closed here

public class ATM {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Account a = new Account(101, "Sakshi");

        try {
            System.out.print("Enter amount to deposit: ");
            double amount = sc.nextDouble();
            a.deposit(amount);
        }
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        int choice;

        do {
            System.out.println("\n--- ATM MENU ---");
            System.out.println("1. Withdraw");
            System.out.println("2. Balance");
            System.out.println("3. Transaction Count");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            try {
                if (choice == 1) {
                    System.out.print("Enter amount to withdraw: ");
                    double amount = sc.nextDouble();
                    a.withdraw(amount);
                }
                else if (choice == 2) {
                    a.showBalance();
                }
                else if (choice == 3) {
                    Account.showCount();
                }
                else if (choice == 4) {
                    System.out.println("Thank You!");
                }
                else {
                    System.out.println("Invalid Choice");
                }
            }
            catch (InsufficientBalanceException e) {
                System.out.println(e.getMessage());
            }
            catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }

        } while (choice != 4);

        sc.close();
    }
}
