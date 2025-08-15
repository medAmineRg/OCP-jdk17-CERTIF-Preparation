package me.medev.exceptions;

/**
 * Custom exception for vehicle-related errors
 */
public class VehicleException extends Exception {
    private final String vehicleId;

    // Constructor with message
    public VehicleException(String message) {
        super(message);
        this.vehicleId = "UNKNOWN";
    }

    // Constructor with message and cause
    public VehicleException(String message, Throwable cause) {
        super(message, cause);
        this.vehicleId = "UNKNOWN";
    }

    // Constructor with all details
    public VehicleException(String message, String vehicleId) {
        super(message);
        this.vehicleId = vehicleId;
    }

    public String getVehicleId() {
        return vehicleId;
    }
}
