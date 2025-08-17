package me.medev.io;

import java.io.*;
import java.util.Scanner;

/**
 * Demonstrates basic I/O operations using streams
 */
public class BasicIODemo {

    public static void demonstrateConsoleIO() {
        // Using Scanner for console input
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Console I/O Demo ===\n");

        // Basic input
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        // Using System.out (PrintStream)
        System.out.printf("Hello, %s! You are %d years old.%n", name, age);

        // Using BufferedReader
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
            System.out.print("Enter a message: ");
            String message = reader.readLine();
            System.out.println("Your message: " + message);
        } catch (IOException e) {
            System.err.println("Error reading input: " + e.getMessage());
        }
    }

    public static void demonstrateFileIO() {
        String fileName = "example.txt";
        String content = "Hello, File I/O!\nThis is a test file.\n";

        // Write to file using FileWriter
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write(content);
            System.out.println("Content written to " + fileName);
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }

        // Read from file using FileReader
        try (FileReader reader = new FileReader(fileName);
                BufferedReader buffReader = new BufferedReader(reader)) {

            System.out.println("\nReading file content:");
            String line;
            while ((line = buffReader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }

        // Using FileInputStream and FileOutputStream for binary data
        try (FileOutputStream fos = new FileOutputStream("binary.dat")) {
            byte[] data = { 65, 66, 67, 68, 69 }; // ASCII values for ABCDE
            fos.write(data);
            System.out.println("\nBinary data written");

            // Read binary data
            try (FileInputStream fis = new FileInputStream("binary.dat")) {
                byte[] readData = fis.readAllBytes();
                System.out.println("Binary data read: " + new String(readData));
            }
        } catch (IOException e) {
            System.err.println("Error with binary I/O: " + e.getMessage());
        }
    }

    public static void demonstrateBufferedIO() {
        String fileName = "buffered_example.txt";

        // Write using BufferedWriter
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.write("Line 1: Buffered Writing");
            writer.newLine();
            writer.write("Line 2: More content");
            writer.newLine();
            System.out.println("Content written using BufferedWriter");
        } catch (IOException e) {
            System.err.println("Error with buffered writing: " + e.getMessage());
        }

        // Read using BufferedReader
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            System.out.println("\nReading with BufferedReader:");
            reader.lines()
                    .forEach(System.out::println);
        } catch (IOException e) {
            System.err.println("Error with buffered reading: " + e.getMessage());
        }
    }

    public static void demonstrateAll() throws IOException {
        demonstrateConsoleIO();
        demonstrateFileIO();
        demonstrateBufferedIO();
    }
}
