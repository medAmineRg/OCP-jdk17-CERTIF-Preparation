package me.medev.oop;

// Sealed class example - only specific classes can extend it
public sealed class Car extends Vehicle permits ElectricCar, HybridCar {
    // Instance fields specific to Car
    private int doors;

    // Constructor
    public Car(String vin, String brand, int year, int doors) {
        super(vin, brand, year);
        this.doors = doors;
    }

    // Implementation of abstract method
    @Override
    public void startEngine() {
        System.out.println("Starting car engine...");
    }

    // Additional methods
    public void honk() {
        System.out.println("Beep beep!");
    }

    // Getter and setter
    public int getDoors() {
        return doors;
    }

    public void setDoors(int doors) {
        this.doors = doors;
    }

    // Inner class example (non-static nested class)
    public class CarMaintenance {
        public void performMaintenance() {
            // Can access outer class instance variables
            System.out.println("Performing maintenance on " + getBrand() + " car");
            service("Oil change", "Tire rotation");
        }
    }
}
