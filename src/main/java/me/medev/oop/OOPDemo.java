package me.medev.oop;

/**
 * Demonstrates Object-Oriented Programming concepts in Java 17
 */
public class OOPDemo {
    public static void demonstrateOOP() {
        System.out.println("=== OOP Demonstration ===\n");

        // 1. Object Creation and Inheritance
        Car car = new Car("ABC123", "Toyota", 2025, 4);
        ElectricCar tesla = new ElectricCar("XYZ789", "Tesla", 2025, 4, 100);
        HybridCar prius = new HybridCar("DEF456", "Toyota", 2025, 4, 20, 40);

        // 2. Polymorphism
        Vehicle[] vehicles = { car, tesla, prius };
        for (Vehicle vehicle : vehicles) {
            System.out.println("\nVehicle info:");
            vehicle.displayInfo();
            vehicle.startEngine(); // Polymorphic method call

            // Pattern matching instanceof (Java 16+)
            if (vehicle instanceof ElectricCar electricCar) {
                electricCar.charge(); // No explicit casting needed
            }
        }

        // 3. Method Overloading
        System.out.println("\nDemonstrating method overloading:");
        car.service(); // No parameters
        car.service("Oil change", "Brake check"); // Varargs

        // 4. Inner Class
        System.out.println("\nDemonstrating inner class:");
        Car.CarMaintenance maintenance = car.new CarMaintenance();
        maintenance.performMaintenance();

        // 5. Enum Usage
        System.out.println("\nDemonstrating enum:");
        for (VehicleType type : VehicleType.values()) {
            System.out.println(type); // Uses custom toString()
        }

        // 6. Record Usage
        System.out.println("\nDemonstrating record:");
        VehicleRecord record = new VehicleRecord("GHI789", "BMW", 2025, VehicleType.SPORTS_CAR);
        System.out.println("Record: " + record); // Uses generated toString()
        System.out.println("Description: " + record.getFullDescription());

        // 7. Object Lifecycle
        System.out.println("\nDemonstrating object lifecycle:");
        System.out.println("Total vehicles created: " + Vehicle.getTotalVehicles());

        // Setting reference to null (eligible for garbage collection)
        car = null;
        // Request garbage collection (no guarantee it will run immediately)
        System.gc();
    }
}
