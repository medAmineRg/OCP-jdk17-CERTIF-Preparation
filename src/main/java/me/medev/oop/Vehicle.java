package me.medev.oop;

/**
 * Abstract base class demonstrating various OOP concepts
 */
public abstract class Vehicle {
    // Instance fields with encapsulation
    private final String vin; // Immutable field
    private String brand;
    private int year;

    // Static field
    private static int totalVehicles = 0;

    // Static initializer block
    static {
        System.out.println("Vehicle class is being initialized");
    }

    // Instance initializer block
    {
        totalVehicles++;
        System.out.println("Creating vehicle #" + totalVehicles);
    }

    // Constructor
    protected Vehicle(String vin, String brand, int year) {
        this.vin = vin;
        this.brand = brand;
        this.year = year;
    }

    // Abstract method - must be implemented by concrete classes
    public abstract void startEngine();

    // Static method
    public static int getTotalVehicles() {
        return totalVehicles;
    }

    // Instance methods
    public void displayInfo() {
        System.out.println("VIN: " + vin);
        System.out.println("Brand: " + brand);
        System.out.println("Year: " + year);
    }

    // Method overloading
    public void service() {
        System.out.println("Performing standard service");
    }

    public void service(String... tasks) {
        System.out.println("Performing specific tasks:");
        for (String task : tasks) {
            System.out.println("- " + task);
        }
    }

    // Getter methods - note: no setter for VIN (immutable)
    public String getVin() {
        return vin;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    // Override methods from Object class
    @Override
    public String toString() {
        return String.format("%d %s (VIN: %s)", year, brand, vin);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (!(obj instanceof Vehicle vehicle))
            return false;
        return vin.equals(vehicle.vin);
    }

    @Override
    public int hashCode() {
        return vin.hashCode();
    }

    // Nested static class
    public static class VehicleBuilder {
        private String vin;
        private String brand;
        private int year;

        public VehicleBuilder setVin(String vin) {
            this.vin = vin;
            return this;
        }

        public VehicleBuilder setBrand(String brand) {
            this.brand = brand;
            return this;
        }

        public VehicleBuilder setYear(int year) {
            this.year = year;
            return this;
        }
    }
}
