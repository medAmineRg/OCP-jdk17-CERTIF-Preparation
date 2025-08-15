package me.medev.oop;

// Another permitted subclass of Car
public final class HybridCar extends Car {
    private int batteryCapacity;
    private int fuelTankCapacity;

    public HybridCar(String vin, String brand, int year, int doors,
            int batteryCapacity, int fuelTankCapacity) {
        super(vin, brand, year, doors);
        this.batteryCapacity = batteryCapacity;
        this.fuelTankCapacity = fuelTankCapacity;
    }

    @Override
    public void startEngine() {
        System.out.println("Starting hybrid powertrain...");
    }

    // Method demonstrating polymorphism
    public void refuel(boolean isElectric) {
        if (isElectric) {
            System.out.println("Charging hybrid battery...");
        } else {
            System.out.println("Refueling hybrid gas tank...");
        }
    }
}
