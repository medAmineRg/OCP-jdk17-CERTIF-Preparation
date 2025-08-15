package me.medev.oop;

// Final class example - cannot be extended
public final class ElectricCar extends Car {
    private int batteryCapacity;
    private int chargeLevel;

    public ElectricCar(String vin, String brand, int year, int doors, int batteryCapacity) {
        super(vin, brand, year, doors);
        this.batteryCapacity = batteryCapacity;
        this.chargeLevel = 100; // Start with full charge
    }

    @Override
    public void startEngine() {
        System.out.println("Starting electric motor...");
    }

    public void charge() {
        System.out.println("Charging electric car...");
        chargeLevel = 100;
    }

    // Method using var for local variable type inference
    public void displayChargeInfo() {
        var percentage = (double) chargeLevel / 100;
        var range = calculateRange(percentage);
        System.out.printf("Charge level: %d%%, Estimated range: %.1f km%n",
                chargeLevel, range);
    }

    private double calculateRange(double chargePercentage) {
        return batteryCapacity * chargePercentage * 0.8; // 0.8 is efficiency factor
    }
}
