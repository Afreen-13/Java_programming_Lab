import java.util.Scanner;
public class practical2
{
   public static void main(String[] args) 
   {
       Scanner sc = new Scanner(System.in);
       int n;
       System.out.println("Enter size of aaray : ");
       n=sc.nextInt();
       int arr[] =new int[n];
       int even=0,odd=0;
      
       System.out.println("Enter "+ n+ " any integer numbers:");
       for (int i = 0; i < n; i++) 
       {
           arr[i]=sc.nextInt();
       }


       for (int i = 0; i < n; i++) 
       {
           if(arr[i]!=0)
           {
        
              if(arr[i]%2==0)
              {
                even++;
              }
              else
              {
               odd++;
                }
           }
        }

        System.out.println("Even number count="+even+"\nOdd number Count="+odd);

        for (int i = 0; i < n; i++) 
       {
           if(arr[i]!=0)
           {
        
              if(arr[i]%2==0)
              {
                System.out.println("Even Number = "+arr[i]);
              }
              else
              {
               System.out.println("Odd Number = "+arr[i]);
              }
           }
        }
   }
}