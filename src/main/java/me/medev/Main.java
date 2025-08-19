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
import me.medev.io.*;
import me.medev.i18n.LocalizationDemo;
import me.medev.jdbc.JDBCDemo;

import java.io.IOException;
import java.util.logging.LogManager;
import java.util.logging.Logger;

/**
 * Main class to demonstrate Java SE 17 certification topics
 * 
 * @author Mohamed-Amine
 */
public class Main {
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) throws IOException {
        // Load logging configuration
        // LogManager.getLogManager().readConfiguration(
        //         Main.class.getResourceAsStream("/logging.properties"));

        // LOGGER.info("=== Java SE 17 Certification Practice ===");

        // // 1. Primitives and Wrappers
        // LOGGER.info("\n=== Primitives and Wrappers Examples ===");
        // PrimitivesAndWrappers.demonstrateTypes();

        // // 2. String Manipulation
        // LOGGER.info("\n=== String Manipulation Examples ===");
        // StringManipulation.demonstrateStrings();

        // // 3. Date-Time API
        // LOGGER.info("\n=== Date-Time API Examples ===");
        // DateTimeExamples.demonstrateDateTime();

        // // 4. Flow Control
        // LOGGER.info("\n=== Flow Control Examples ===");
        // FlowControlExamples.demonstrateFlowControl();

        // // 5. Object-Oriented Programming
        // LOGGER.info("\n=== OOP Examples ===");
        // OOPDemo.demonstrateOOP();

        // // 6. Exception Handling
        // LOGGER.info("\n=== Exception Handling Examples ===");
        // ExceptionHandlingDemo.demonstrateExceptionHandling();

        // // 7. Collections
        // LOGGER.info("\n=== Collections Examples ===");
        // CollectionsDemo.demonstrateAll();

        // // 8. Streams and Lambda Expressions
        // LOGGER.info("\n=== Streams and Lambda Examples ===");
        // StreamsDemo.demonstrateAll();

        // // 9. Concurrent Programming
        // LOGGER.info("\n=== Concurrent Programming Examples ===");
        // try {
        //     ThreadDemo.demonstrateThreads();
        // } catch (Exception e) {
        //     // TODO Auto-generated catch block
        //     e.printStackTrace();
        // }
        // ConcurrentCollectionsDemo.demonstrateAll();

        // 10. I/O Operations
        LOGGER.info("\n=== I/O Examples ===");
        SerializationDemo.demonstrateAll();
        PathApiDemo.demonstratePathOperations();

        // 11. JDBC
        LOGGER.info("\n=== JDBC Examples ===");
        JDBCDemo.demonstrateAll();

        // 12. Localization
        LOGGER.info("\n=== Localization Examples ===");
        LocalizationDemo.demonstrateAll();
    }
}