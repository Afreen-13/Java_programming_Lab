
import java.util.Scanner;

// Share Market Class
class ShareMarket
{
    int availableShares = 10;

    // Synchronized method
    synchronized void purchaseShares(String buyer, int shares)
    {
        System.out.println("\n" + buyer + " wants to purchase "
                           + shares + " shares.");

        if(availableShares >= shares)
        {
            System.out.println("Shares available: " + availableShares);

            availableShares = availableShares - shares;

            System.out.println(buyer + " purchased "
                               + shares + " shares successfully.");

            System.out.println("Remaining Shares: " + availableShares);
        }
        else
        {
            System.out.println("Sorry " + buyer
                               + ", insufficient shares available.");
        }
    }
}

// Buyer Thread Class
class Buyer extends Thread
{
    ShareMarket market;
    int shares;

    Buyer(ShareMarket market, String name, int shares)
    {
        super(name);
        this.market = market;
        this.shares = shares;
    }

    public void run()
    {
        market.purchaseShares(getName(), shares);
    }
}

// Main Class
public class Practical9
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        ShareMarket market = new ShareMarket();

        System.out.println("===== SHARE MARKET APPLICATION =====");
        System.out.println("Total Available Shares: "
                           + market.availableShares);

        System.out.print("Enter shares for Buyer 1: ");
        int s1 = sc.nextInt();

        System.out.print("Enter shares for Buyer 2: ");
        int s2 = sc.nextInt();

        System.out.print("Enter shares for Buyer 3: ");
        int s3 = sc.nextInt();

        // Creating multiple buyer threads
        Buyer b1 = new Buyer(market, "Buyer 1", s1);
        Buyer b2 = new Buyer(market, "Buyer 2", s2);
        Buyer b3 = new Buyer(market, "Buyer 3", s3);

        // Starting threads
        b1.start();
        b2.start();
        b3.start();

        try
        {
            // Waiting for all buyers
            b1.join();
            b2.join();
            b3.join();
        }
        catch(InterruptedException e)
        {
            System.out.println(e);
        }

        System.out.println("\n===== FINAL SHARE DETAILS =====");
        System.out.println("Remaining Shares: "
                           + market.availableShares);

        sc.close();
    }
}
