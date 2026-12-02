
import java.util.Scanner;

// Custom Checked Exception
class InsufficientBalanceException extends Exception
{
    public InsufficientBalanceException(String message)
    {
        super(message);
    }
}

// Account Class
class Account
{
    // Encapsulated data members
    private int accountNumber;
    private String accountHolder;
    private double balance;

    // Static data member
    static int userCount;

    // Static block
    static
    {
        userCount = 0;
        System.out.println("Welcome to ATM Machine");
    }

    // Constructor
    Account(int accountNumber, String accountHolder, double balance)
    {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // Deposit method
    void deposit(double amount)
    {
        if(amount <= 0)
        {
            throw new IllegalArgumentException(
                "Amount must be greater than zero");
        }

        balance = balance + amount;
        userCount++;

        System.out.println("Amount Deposited Successfully.");
    }

    // Withdrawal method
    void withdraw(double amount)
        throws InsufficientBalanceException
    {
        if(amount <= 0)
        {
            throw new IllegalArgumentException(
                "Amount must be greater than zero");
        }

        if(amount > balance)
        {
            throw new InsufficientBalanceException(
                "Insufficient Balance!");
        }

        balance = balance - amount;
        userCount++;

        System.out.println("Amount Withdrawn Successfully.");
    }

    // Balance inquiry method
    void checkBalance()
    {
        System.out.println("Current Balance: Rs. " + balance);
        userCount++;
    }

    // Static method
    static void displayUserCount()
    {
        System.out.println("Total ATM Transactions: " + userCount);
    }
}

// Main Class
public class Practical4
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        Account acc = new Account(101, "Afreen", 5000);

        int choice;
        double amount;

        do
        {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Balance Inquiry");
            System.out.println("4. Display Transaction Count");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            try
            {
                switch(choice)
                {
                    case 1:
                        System.out.print("Enter deposit amount: ");
                        amount = sc.nextDouble();
                        acc.deposit(amount);
                        break;

                    case 2:
                        System.out.print("Enter withdrawal amount: ");
                        amount = sc.nextDouble();

                        try
                        {
                            acc.withdraw(amount);
                        }
                        catch(InsufficientBalanceException e)
                        {
                            System.out.println("Exception: " +
                                               e.getMessage());
                        }
                        break;

                    case 3:
                        acc.checkBalance();
                        break;

                    case 4:
                        Account.displayUserCount();
                        break;

                    case 5:
                        System.out.println("Thank you for using ATM.");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }
            }
            catch(IllegalArgumentException e)
            {
                System.out.println("Unchecked Exception: " +
                                   e.getMessage());
            }
            catch(java.util.InputMismatchException e)
            {
                System.out.println("Invalid input! Enter numbers only.");
                sc.nextLine();
            }

        } while(choice != 5);

        sc.close();
    }
}
