class ShareMarket
{
    int availableShare = 100;

    // Synchronized method
    synchronized void buyShares(String buyer, int quantity)
    {
        System.out.println(buyer + " wants to buy " + quantity + " shares.");

        if (quantity <= availableShare)
        {
            System.out.println("Order processing for " + buyer);

            availableShare = availableShare - quantity;

            System.out.println(buyer + " successfully purchased " + quantity + " shares");
            System.out.println("Available shares = " + availableShare);
        }
        else
        {
            System.out.println("Order failed for " + buyer);
        }
    }
}

class Buyer extends Thread
{
    private ShareMarket market;
    private int quantity;

    // Constructor
    Buyer(ShareMarket market, String name, int quantity)
    {
        super(name);
        this.market = market;
        this.quantity = quantity;
    }

    // Thread execution
    @Override 
    public void run()
    {
        market.buyShares(getName(), quantity);
    }
}

public class ShareMarketApplication
{
    public static void main(String[] args)
    {
        ShareMarket market = new ShareMarket();

        Buyer b1 = new Buyer(market, "buyer-1", 40);
        Buyer b2 = new Buyer(market, "buyer-2", 60);
        Buyer b3 = new Buyer(market, "buyer-3", 30);

        b1.start();
        b2.start();
        b3.start();
    }
}

