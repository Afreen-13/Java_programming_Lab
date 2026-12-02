
class MyThread extends Thread
{
    // Constructor
    MyThread(String name)
    {
        super(name);
    }

    // Run method
    public void run()
    {
        for(int i = 1; i <= 3; i++)
        {
            System.out.println(getName() + " : " + i);

            try
            {
                Thread.sleep(500);
            }
            catch(InterruptedException e)
            {
                System.out.println(e);
            }
        }
    }
}

// Runnable Interface
class MyRunnable implements Runnable
{
    public void run()
    {
        for(int i = 1; i <= 3; i++)
        {
            System.out.println(Thread.currentThread().getName()
                               + " : " + i);

            try
            {
                Thread.sleep(500);
            }
            catch(InterruptedException e)
            {
                System.out.println(e);
            }
        }
    }
}

// Main Class
public class Practical_8
{
    public static void main(String[] args)
    {
        // Creating thread using Thread class
        MyThread t1 = new MyThread("Thread-1");

        // Creating thread using Runnable interface
        MyRunnable obj = new MyRunnable();
        Thread t2 = new Thread(obj, "Thread-2");

        // Setting thread priorities
        t1.setPriority(Thread.MAX_PRIORITY);
        t2.setPriority(Thread.MIN_PRIORITY);

        System.out.println("Thread Demonstration");

        System.out.println("Thread 1 Priority: "
                           + t1.getPriority());

        System.out.println("Thread 2 Priority: "
                           + t2.getPriority());

        // Starting threads
        t1.start();
        t2.start();

        try
        {
            // Main thread waits for t1 and t2
            t1.join();
            t2.join();
        }
        catch(InterruptedException e)
        {
            System.out.println(e);
        }

        System.out.println("Thread 1 Alive: " + t1.isAlive());
        System.out.println("Thread 2 Alive: " + t2.isAlive());

        System.out.println("Main Thread Completed.");
    }
}
