package me.medev.flow;

import java.util.Random;

/**
 * Examples of Program Flow Control in Java 17
 * - if/else statements
 * - switch statements and expressions
 * - loops (for, enhanced for, while, do-while)
 * - break and continue
 */
public class FlowControlExamples {

    public static void demonstrateFlowControl() {
        Random random = new Random();

        // 1. if/else statements
        System.out.println("=== If/Else Examples ===");
        int score = random.nextInt(100);

        // Simple if-else
        if (score >= 60) {
            System.out.println("Score " + score + ": Pass");
        } else {
            System.out.println("Score " + score + ": Fail");
        }

        // Multiple if-else (grading system)
        String grade;
        if (score >= 90) {
            grade = "A";
        } else if (score >= 80) {
            grade = "B";
        } else if (score >= 70) {
            grade = "C";
        } else if (score >= 60) {
            grade = "D";
        } else {
            grade = "F";
        }
        System.out.println("Grade: " + grade);

        // 2. Switch Statement and Expression Examples
        System.out.println("\n=== Switch Examples ===");

        // Modern switch expression (Java 12+)
        String dayType = switch (random.nextInt(7) + 1) {
            case 1, 7 -> "Weekend";
            case 2, 3, 4, 5, 6 -> "Weekday";
            default -> "Invalid day";
        };
        System.out.println("Day type: " + dayType);

        // Switch statement with yield (Java 13+)
        String season = switch (random.nextInt(12) + 1) {
            case 12, 1, 2 -> {
                System.out.println("Brr, it's cold!");
                yield "Winter";
            }
            case 3, 4, 5 -> {
                System.out.println("Flowers are blooming!");
                yield "Spring";
            }
            case 6, 7, 8 -> {
                System.out.println("Time for the beach!");
                yield "Summer";
            }
            case 9, 10, 11 -> {
                System.out.println("Leaves are falling!");
                yield "Fall";
            }
            default -> "Invalid month";
        };
        System.out.println("Season: " + season);

        // 3. Loop Examples
        System.out.println("\n=== Loop Examples ===");

        // For loop with break
        System.out.println("Finding first number divisible by both 3 and 5:");
        for (int i = 1; i <= 100; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("Found: " + i);
                break; // Exit loop after finding first number
            }
        }

        // For loop with continue
        System.out.println("\nPrinting odd numbers up to 5:");
        for (int i = 0; i <= 5; i++) {
            if (i % 2 == 0) {
                continue; // Skip even numbers
            }
            System.out.println(i);
        }

        // Enhanced for loop (for-each)
        System.out.println("\nIterating through an array:");
        String[] fruits = { "Apple", "Banana", "Orange" };
        for (String fruit : fruits) {
            System.out.println("Fruit: " + fruit);
        }

        // While loop
        System.out.println("\nWhile loop example:");
        int count = 0;
        while (count < 3) {
            System.out.println("Count is: " + count);
            count++;
        }

        // Do-while loop
        System.out.println("\nDo-while loop example:");
        int number;
        do {
            number = random.nextInt(10);
            System.out.println("Generated number: " + number);
        } while (number == 0); // Repeat until non-zero number is generated

        // Nested loops with labels
        System.out.println("\nNested loops with label example:");
        outerLoop: for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i * j > 5) {
                    System.out.println("Breaking outer loop when i=" + i + ", j=" + j);
                    break outerLoop;
                }
                System.out.println("i=" + i + ", j=" + j);
            }
        }
    }
}
