package me.medev.exceptions;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.SQLException;
import java.util.Scanner;

/**
 * Demonstrates different exception handling techniques in Java
 */
public class ExceptionHandlingDemo {

    public static void demonstrateExceptionHandling() {
        System.out.println("=== Exception Handling Examples ===\n");

        // 1. Basic try-catch
        try {
            System.out.println("1. Basic try-catch example:");
            int result = divide(10, 0);
            System.out.println("Result: " + result); // Won't be executed
        } catch (ArithmeticException e) {
            System.out.println("Caught arithmetic exception: " + e.getMessage());
        }

        // 2. Multiple catch blocks
        try {
            System.out.println("\n2. Multiple catch blocks example:");
            Object[] array = new String[3];
            array[0] = Integer.valueOf(42); // ClassCastException
            System.out.println(array[5]); // ArrayIndexOutOfBoundsException
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index problem: " + e.getMessage());
        } catch (ClassCastException e) {
            System.out.println("Type casting problem: " + e.getMessage());
        }

        // 3. Multi-catch block (Java 7+)
        try {
            System.out.println("\n3. Multi-catch example:");
            Path path = Path.of("nonexistent.txt");
            Files.readAllLines(path);
        } catch (IOException | SecurityException e) {
            System.out.println("Caught either IO or Security exception: " + e.getMessage());
        }

        // 4. try-with-resources (Java 7+)
        System.out.println("\n4. Try-with-resources example:");
        Path filePath = Path.of("test.txt");
        try (FileWriter writer = new FileWriter(filePath.toFile());
                FileReader reader = new FileReader(filePath.toFile())) {

            writer.write("Hello, Java 17!");

            // Reading what we just wrote
            char[] buffer = new char[100];
            int charsRead = reader.read(buffer);
            System.out.println("Read " + charsRead + " characters");

        } catch (IOException e) {
            System.out.println("IO operation failed: " + e.getMessage());
        } finally {
            // Clean up (if needed)
            try {
                Files.deleteIfExists(filePath);
            } catch (IOException e) {
                System.err.println("Failed to delete test file");
            }
        }

        // 5. Custom exception
        try {
            System.out.println("\n5. Custom exception example:");
            validateVehicle("", "ABC123");
        } catch (VehicleException e) {
            System.out.println("Vehicle validation failed: " + e.getMessage() +
                    " (Vehicle ID: " + e.getVehicleId() + ")");
        }

        // 6. Exception chaining
        try {
            System.out.println("\n6. Exception chaining example:");
            processVehicleData("invalid_file.txt");
        } catch (VehicleException e) {
            System.out.println("Root cause: " + e.getCause().getMessage());
            System.out.println("Full stack trace:");
            e.printStackTrace();
        }
    }

    // Method that throws an exception
    private static int divide(int a, int b) {
        return a / b;
    }

    // Method demonstrating custom exception
    private static void validateVehicle(String brand, String vin) throws VehicleException {
        if (brand == null || brand.trim().isEmpty()) {
            throw new VehicleException("Brand cannot be empty", vin);
        }
    }

    // Method demonstrating exception chaining
    private static void processVehicleData(String filename) throws VehicleException {
        try {
            Files.readAllLines(Path.of(filename));
        } catch (IOException e) {
            // Wrap the IOException in our custom exception
            throw new VehicleException("Failed to process vehicle data", e);
        }
    }

    // Method demonstrating try-with-resources with custom AutoCloseable
    private static void demonstrateCustomResource() {
        try (VehicleScanner scanner = new VehicleScanner()) {
            scanner.scan();
        } catch (Exception e) {
            System.out.println("Scanner error: " + e.getMessage());
        }
    }

    // Custom AutoCloseable class
    static class VehicleScanner implements AutoCloseable {
        public void scan() {
            System.out.println("Scanning vehicle...");
        }

        @Override
        public void close() {
            System.out.println("Closing scanner...");
        }
    }
}
