class Mythread extends Thread
{
   public void run()
   {
     for(int i=1;i<=5;i++)
     {
        System.out.println(getName()+":"+i);
     
     try
     {
        Thread.sleep(1000);
     }
     catch(InterruptedException e)
     {
       System.out.println(e.getMessage());
     }
     }
   } 
}

public class Demo{
    public static void main(String[] args) {
        Mythread t1 =new Mythread();
        t1.setName("Thread.A");
        t1.start();
    }
}