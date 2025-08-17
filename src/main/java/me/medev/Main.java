package me.medev;

import me.medev.primitives.PrimitivesAndWrappers;
import me.medev.strings.StringManipulation;
import me.medev.datetime.DateTimeExamples;
import me.medev.flow.FlowControlExamples;
import me.medev.oop.OOPDemo;
import me.medev.exceptions.ExceptionHandlingDemo;
import me.medev.collections.CollectionsDemo;
import me.medev.streams.StreamsDemo;
import me.medev.concurrent.*;

/**
 * Main class to demonstrate Java SE 17 certification topics
 * 
 * @author Mohamed-Amine
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Java SE 17 Certification Practice ===\n");

        // 1. Primitives and Wrappers
        System.out.println("\n=== Primitives and Wrappers Examples ===");
        PrimitivesAndWrappers.demonstrateTypes();

        // 2. String Manipulation
        System.out.println("\n=== String Manipulation Examples ===");
        StringManipulation.demonstrateStrings();

        // 3. Date-Time API
        System.out.println("\n=== Date-Time API Examples ===");
        DateTimeExamples.demonstrateDateTime();

        // 4. Flow Control
        System.out.println("\n=== Flow Control Examples ===");
        FlowControlExamples.demonstrateFlowControl();

        // 5. Object-Oriented Programming
        System.out.println("\n=== OOP Examples ===");
        OOPDemo.demonstrateOOP();

        // 6. Exception Handling
        System.out.println("\n=== Exception Handling Examples ===");
        // ExceptionHandlingDemo.demonstrateExceptionHandling();

        // 7. Collections
        System.out.println("\n=== Collections Examples ===");
        CollectionsDemo.demonstrateAll();

        // 8. Streams and Lambda Expressions
        System.out.println("\n=== Streams and Lambda Examples ===");
        StreamsDemo.demonstrateAll();

        // 9. Concurrent Programming
        System.out.println("\n=== Concurrent Programming Examples ===");
        ThreadDemo.demonstrateThreads();
        ConcurrentCollectionsDemo.demonstrateAll();
    }
}