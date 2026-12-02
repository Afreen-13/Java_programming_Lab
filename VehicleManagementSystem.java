
// Abstract Base Class
abstract class Vehicle
{
    String brand;
    String model;
    double price;

    // Constructor
    Vehicle(String brand, String model, double price)
    {
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    // Abstract Method
    abstract void displayDetails();
}

// Car Subclass
class Car extends Vehicle
{
    int seatingCapacity;

    Car(String brand, String model, double price, int seatingCapacity)
    {
        super(brand, model, price);
        this.seatingCapacity = seatingCapacity;
    }

    // Method Overriding
    @Override
    void displayDetails()
    {
        System.out.println("\n--- Car Details ---");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: Rs. " + price);
        System.out.println("Seating Capacity: " + seatingCapacity);
    }
}

// Bike Subclass
class Bike extends Vehicle
{
    int engineCC;

    Bike(String brand, String model, double price, int engineCC)
    {
        super(brand, model, price);
        this.engineCC = engineCC;
    }

    // Method Overriding
    @Override
    void displayDetails()
    {
        System.out.println("\n--- Bike Details ---");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: Rs. " + price);
        System.out.println("Engine Capacity: " + engineCC + " CC");
    }
}

// Truck Subclass
class Truck extends Vehicle
{
    double loadCapacity;

    Truck(String brand, String model, double price, double loadCapacity)
    {
        super(brand, model, price);
        this.loadCapacity = loadCapacity;
    }

    // Method Overriding
    @Override
    void displayDetails()
    {
        System.out.println("\n--- Truck Details ---");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: Rs. " + price);
        System.out.println("Load Capacity: " + loadCapacity + " Tons");
    }
}

// Main Class
public class VehicleManagementSystem
{
    public static void main(String[] args)
    {
        System.out.println("===== VEHICLE MANAGEMENT SYSTEM =====");

        // Dynamic Method Dispatch
        Vehicle v;

        // Car Object
        v = new Car("Tata", "Nexon", 1200000, 5);
        v.displayDetails();

        // Bike Object
        v = new Bike("Honda", "Shine", 85000, 125);
        v.displayDetails();

        // Truck Object
        v = new Truck("Ashok Leyland", "Eicher", 2500000, 10);
        v.displayDetails();

        System.out.println("\nVehicle Management System Completed.");
    }
}
