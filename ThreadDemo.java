class  MyRunnable implements Runnable
{
    public void run()
    {
        for (int i = 0; i < 5; i++) 
        {
            System.out.println("Thread A:"+i);
            try
            {
                Thread.sleep(500);
            }
            catch(InterruptedException e)
            {
                System.out.println("InterruptedException"+e);
            }
        }
    }
} 
class MyThread extends Thread
{
    public void run()
    {
        for (int i = 0; i < 5; i++) 
        {
            System.out.println("Thread B:"+i);
            try
            {
                Thread.sleep(500);
            }
            catch(InterruptedException e)
            {
                System.out.println("InterruptedException"+e);
            }
        }
    }
}   
public class ThreadDemo 
{
    public static void main(String[] args) 
    {
        MyRunnable r = new MyRunnable();
        Thread t1 = new Thread(r);
        MyThread t2 = new MyThread();
        t1.start();
        t2.start();

            try  
            {
                t1.join();
                t2.join();
            }
            catch(InterruptedException e)
            {
                System.out.println("InterruptedException"+e);
            }
        
        System.out.println("Both thread Executed Successfully!!");

    }
}
