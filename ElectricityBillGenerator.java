import java.util.Scanner;
interface ElectricityBill
{
    double calculateBill();
}

class InvalidUnitException extends Exception
{
    //custom Exception
    public InvalidUnitException(String message)
    {
        super(message);
    }
}

//commercial customer
class CommercialCustomer implements ElectricityBill
{
    public int units ;
     CommercialCustomer(int units) throws InvalidUnitException
    {
        if(units<0)
        {
            throw new InvalidUnitException("units cannot be -ve"); 
        }
        this.units=units;
    }
    public double calculateBill()
    {
        return units*6.0;
    }
}

 class DomesticCustomer implements ElectricityBill
{
    public int units;

    DomesticCustomer(int units) throws InvalidUnitException
    {
        if(units<0)
        {
            throw new InvalidUnitException("Unit Cannot Be Negative");
        }
        this.units=units;
    }
    public double calculateBill()
    {
          return units*10.0;  
    }
}

public class ElectricityBillGenerator
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        try{
        System.out.println("Enter units for commercial customer:");//input for commercial customer
        System.out.println("Enter units for Domestic customer:");//input for Domestic customer
        int CommercialUnit=sc.nextInt();
        int DomesticUnit=sc.nextInt();
            //creating an object 
            ElectricityBill commercial = new CommercialCustomer(CommercialUnit);
            System.out.println("Commercial traffic = "+commercial.calculateBill());

            ElectricityBill Domestic = new DomesticCustomer(DomesticUnit);
            System.out.println("Domestic traffic = "+Domestic.calculateBill());
        } 
        catch (InvalidUnitException e) 
        { 
             System.out.println("Error:"+e.getMessage());
        }
        sc.close();
    }
}