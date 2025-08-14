package me.medev;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

/**
 * Java SE 17 Certification Practice
 * Topic: Handling Data Types, Date-Time API, and String Manipulation
 * 
 * @author Mohamed-Amine
 */
public class Main {
    public static void main(String[] args) {
        // 1. Primitive Types and Wrapper Classes
        System.out.println("=== Primitives and Wrappers ===");
        int primitiveInt = 42;
        Integer wrappedInt = Integer.valueOf(primitiveInt); // boxing
        double result = Math.pow(primitiveInt, 2); // Using Math API
        System.out.println("Math.pow(" + primitiveInt + ", 2) = " + result);

        // Type promotion and casting
        byte b = 10;
        short s = 20;
        int i = b + s; // promotion to int
        long l = i; // implicit casting
        int backToInt = (int) l; // explicit casting

        // 2. String and StringBuilder
        System.out.println("\n=== String Manipulation ===");
        String text = "Hello";
        StringBuilder sb = new StringBuilder(text);
        sb.append(" World");
        System.out.println("StringBuilder result: " + sb);

        // Text Block (Java 15+)
        String textBlock = """
                This is a text block.
                It can span multiple lines
                with proper indentation.
                """;
        System.out.println("Text Block:\n" + textBlock);

        // 3. Date-Time API
        System.out.println("\n=== Date-Time API ===");

        // Current date and time
        LocalDateTime now = LocalDateTime.now();
        System.out.println("Current date and time: " + now);

        // Working with different time zones
        ZoneId tokyo = ZoneId.of("Asia/Tokyo");
        ZonedDateTime tokyoTime = now.atZone(ZoneId.systemDefault())
                .withZoneSameInstant(tokyo);
        System.out.println("Tokyo time: " + tokyoTime);

        // Period and Duration
        LocalDate today = LocalDate.now();
        LocalDate futureDate = today.plusMonths(3);
        Period period = Period.between(today, futureDate);
        System.out.println("Period until " + futureDate + ": " + period);

        // Duration for time-based amounts
        Instant start = Instant.now();
        Instant end = start.plus(2, ChronoUnit.HOURS);
        Duration duration = Duration.between(start, end);
        System.out.println("Duration: " + duration.toHours() + " hours");

        // Formatting dates
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM dd, yyyy HH:mm");
        System.out.println("Formatted date: " + now.format(formatter));
    }
}