import java.util.Scanner;
class Vehicle {
    String brand;
    int speed;
    Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }
    void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);
    }
}
class Car extends Vehicle {
    int numberOfDoors;
    Car(String brand, int speed, int numberOfDoors) {
        super(brand, speed);
        this.numberOfDoors = numberOfDoors;
    }
    void displayDetails() {
        System.out.println("\nCar Details:");
        super.displayDetails();
        System.out.println("Number of Doors: " + numberOfDoors);
    }
}
class Bike extends Vehicle {
    String bikeType;
    Bike(String brand, int speed, String bikeType) {
        super(brand, speed);
        this.bikeType = bikeType;
    }
    void displayDetails() {
        System.out.println("\nBike Details:");
        super.displayDetails();
        System.out.println("Bike Type: " + bikeType);
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Car Brand:");
        String cb = sc.nextLine();
        System.out.println("Enter Car Speed:");
        int cs = sc.nextInt();
        System.out.println("Enter Number of Doors:");
        int doors = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Bike Brand:");
        String bb = sc.nextLine();
        System.out.println("Enter Bike Speed:");
        int bs = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Bike Type:");
        String type = sc.nextLine();
        Car c = new Car(cb, cs, doors);
        Bike b = new Bike(bb, bs, type);
        c.displayDetails();
        b.displayDetails();
        sc.close();
    }
}