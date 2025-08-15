package me.medev.oop;

// Enum example with fields, constructor, and methods
public enum VehicleType {
    SEDAN(4, "Family car"),
    SUV(5, "Sport Utility Vehicle"),
    SPORTS_CAR(2, "Performance vehicle"),
    VAN(3, "Utility vehicle");

    private final int seatRows;
    private final String description;

    // Enum constructor
    VehicleType(int seatRows, String description) {
        this.seatRows = seatRows;
        this.description = description;
    }

    // Instance methods
    public int getSeatRows() {
        return seatRows;
    }

    public String getDescription() {
        return description;
    }

    // Override toString for custom string representation
    @Override
    public String toString() {
        return name().toLowerCase().replace('_', ' ') +
                " (" + description + ", " + seatRows + " rows)";
    }
}
