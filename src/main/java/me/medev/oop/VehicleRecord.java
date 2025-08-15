package me.medev.oop;

// Record example (Java 16+)
public record VehicleRecord(
        String vin,
        String brand,
        int year,
        VehicleType type) {
    // Compact constructor for validation
    public VehicleRecord {
        if (vin == null || vin.isEmpty()) {
            throw new IllegalArgumentException("VIN cannot be null or empty");
        }
        if (year < 1886) { // First automobile was built in 1886
            throw new IllegalArgumentException("Invalid year");
        }
    }

    // Additional methods can be added
    public String getFullDescription() {
        return String.format("%d %s %s (VIN: %s)",
                year, brand, type.getDescription(), vin);
    }

    // Static method
    public static VehicleRecord createDefault(String vin) {
        return new VehicleRecord(vin, "Unknown", 2025, VehicleType.SEDAN);
    }
}
