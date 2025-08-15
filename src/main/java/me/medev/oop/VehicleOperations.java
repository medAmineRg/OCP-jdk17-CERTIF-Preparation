package me.medev.oop;

// Interface example
public interface VehicleOperations {
    // Abstract method (implicitly public and abstract)
    void operate();

    // Default method
    default void startOperation() {
        System.out.println("Starting vehicle operation");
        operate();
    }

    // Static method
    static void displaySafetyInfo() {
        System.out.println("Please follow safety guidelines while operating the vehicle");
    }

    // Private method (can be used by default methods)
    private void logOperation(String operation) {
        System.out.println("Logging operation: " + operation);
    }
}
