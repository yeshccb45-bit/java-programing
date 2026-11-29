//PROGRAM 2:  Write a program to explain the concept of constructor overloading.
public class Smartphone {
    // Instance variables
    String brand;
    String model;
    int storageGB;

    // Default Constructor (no parameters)
    public Smartphone() {
        this.brand = "Unknown";
        this.model = "Generic Model";
        this.storageGB = 0;
    }

    // Constructor with two parameters (brand and model)
    public Smartphone(String brand, String model) {
        this.brand = brand;
        this.model = model;
        this.storageGB = 128; // Default storage if not specified
    }

    // Constructor with three parameters (brand, model, and storageGB)
    public Smartphone(String brand, String model, int storageGB) {
        this.brand = brand;
        this.model = model;
        this.storageGB = storageGB;
    }

    // Method to display smartphone details
    public void displayDetails() {
        System.out.println("Brand: " + brand + "\n, Model: " + model + "\n, Storage: " + storageGB + "GB\n");
    }

    // Main method to demonstrate constructor overloading
    public static void main(String[] args) {
        // Create an object using the default constructor
        Smartphone phone1 = new Smartphone();
        System.out.print("Phone 1 details: ");
        phone1.displayDetails();

        // Create an object using the two-parameter constructor
        Smartphone phone2 = new Smartphone("Apple", "iPhone 15");
        System.out.print("Phone 2 details: ");
        phone2.displayDetails();

        // Create an object using the three-parameter constructor
        Smartphone phone3 = new Smartphone("Samsung", "Galaxy S24", 256);
        System.out.print("Phone 3 details: ");
        phone3.displayDetails();
    }
}
