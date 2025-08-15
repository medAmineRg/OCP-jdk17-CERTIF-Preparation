package me.medev.streams;

import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;
import java.util.function.*;
import static java.util.stream.Collectors.*;

/**
 * Demonstrates Stream API and Lambda expressions in Java
 */
public class StreamsDemo {

    public static void demonstrateBasicStreams() {
        System.out.println("=== Basic Stream Operations ===\n");

        List<Product> products = Product.getSampleProducts();

        // 1. Filter and Map
        System.out.println("Expensive products (>$5):");
        products.stream()
                .filter(p -> p.price() > 5.0)
                .map(Product::name)
                .forEach(name -> System.out.println("- " + name));

        // 2. Sorting
        System.out.println("\nProducts sorted by price (ascending):");
        products.stream()
                .sorted(Comparator.comparingDouble(Product::price))
                .map(p -> String.format("%s: $%.2f", p.name(), p.price()))
                .forEach(System.out::println);

        // 3. Find operations
        Optional<Product> firstExpensive = products.stream()
                .filter(p -> p.price() > 10.0)
                .findFirst();
        System.out.println("\nFirst expensive product: " +
                firstExpensive.map(Product::name).orElse("None found"));

        // 4. Match operations
        boolean allInStock = products.stream().allMatch(Product::isInStock);
        boolean anyExpensive = products.stream().anyMatch(p -> p.price() > 10.0);
        boolean noneExpired = products.stream().noneMatch(p -> p.expiryDate().isBefore(LocalDate.now()));

        System.out.println("\nStock status:");
        System.out.println("All in stock? " + allInStock);
        System.out.println("Any expensive? " + anyExpensive);
        System.out.println("All valid expiry? " + noneExpired);
    }

    public static void demonstratePrimitiveStreams() {
        System.out.println("\n=== Primitive Streams ===\n");

        // IntStream
        IntStream.range(1, 5)
                .forEach(i -> System.out.print(i + " "));
        System.out.println();

        // DoubleStream with statistics
        DoubleSummaryStatistics priceStats = Product.getSampleProducts().stream()
                .mapToDouble(Product::price)
                .summaryStatistics();

        System.out.println("\nPrice Statistics:");
        System.out.println("Average: $" + String.format("%.2f", priceStats.getAverage()));
        System.out.println("Min: $" + String.format("%.2f", priceStats.getMin()));
        System.out.println("Max: $" + String.format("%.2f", priceStats.getMax()));
        System.out.println("Sum: $" + String.format("%.2f", priceStats.getSum()));
    }

    public static void demonstrateAdvancedOperations() {
        System.out.println("\n=== Advanced Stream Operations ===\n");

        List<Product> products = Product.getSampleProducts();

        // 1. Grouping
        Map<String, List<Product>> byCategory = products.stream()
                .collect(groupingBy(Product::category));

        System.out.println("Products by category:");
        byCategory.forEach((category, prods) -> {
            System.out.println("\n" + category + ":");
            prods.forEach(p -> System.out.println("- " + p.name()));
        });

        // 2. Partitioning
        Map<Boolean, List<Product>> partitioned = products.stream()
                .collect(partitioningBy(p -> p.price() < 5.0));

        System.out.println("\nProducts partitioned by price < $5:");
        partitioned.forEach((affordable, prods) -> {
            System.out.println("\n" + (affordable ? "Affordable:" : "Expensive:"));
            prods.forEach(p -> System.out.printf("- %s ($%.2f)%n", p.name(), p.price()));
        });

        // 3. Complex reduction
        Map<String, DoubleSummaryStatistics> categoryStats = products.stream()
                .collect(groupingBy(
                        Product::category,
                        summarizingDouble(Product::price)));

        System.out.println("\nCategory Statistics:");
        categoryStats.forEach((category, stats) -> {
            System.out.printf("%n%s:%n", category);
            System.out.printf("  Avg: $%.2f%n", stats.getAverage());
            System.out.printf("  Min: $%.2f%n", stats.getMin());
            System.out.printf("  Max: $%.2f%n", stats.getMax());
        });
    }

    public static void demonstrateParallelStreams() {
        System.out.println("\n=== Parallel Streams ===\n");

        List<Product> products = Product.getSampleProducts();

        // Parallel processing
        long startTime = System.nanoTime();
        double totalParallel = products.parallelStream()
                .filter(Product::isInStock)
                .mapToDouble(Product::price)
                .sum();
        long parallelTime = System.nanoTime() - startTime;

        // Sequential processing
        startTime = System.nanoTime();
        double totalSequential = products.stream()
                .filter(Product::isInStock)
                .mapToDouble(Product::price)
                .sum();
        long sequentialTime = System.nanoTime() - startTime;

        System.out.println("Total price (parallel): $" + String.format("%.2f", totalParallel));
        System.out.println("Total price (sequential): $" + String.format("%.2f", totalSequential));
        System.out.println("Parallel time: " + parallelTime + "ns");
        System.out.println("Sequential time: " + sequentialTime + "ns");
    }

    public static void demonstrateFunctionalInterfaces() {
        System.out.println("\n=== Functional Interfaces ===\n");

        List<Product> products = Product.getSampleProducts();

        // Predicate
        Predicate<Product> isExpensive = p -> p.price() > 5.0;
        Predicate<Product> isInStock = Product::isInStock;
        Predicate<Product> isExpensiveAndInStock = isExpensive.and(isInStock);

        // Function
        Function<Product, String> productSummary = p -> String.format("%s ($%.2f)", p.name(), p.price());

        // Consumer
        Consumer<Product> printProduct = p -> System.out.printf("%s: $%.2f, In Stock: %s%n",
                p.name(), p.price(), p.isInStock());

        // Supplier
        Supplier<Product> randomProduct = () -> {
            List<Product> productList = Product.getSampleProducts();
            return productList.get(new Random().nextInt(productList.size()));
        };

        System.out.println("Expensive and in-stock products:");
        products.stream()
                .filter(isExpensiveAndInStock)
                .map(productSummary)
                .forEach(System.out::println);

        System.out.println("\nRandom product:");
        printProduct.accept(randomProduct.get());
    }

    public static void demonstrateAll() {
        demonstrateBasicStreams();
        demonstratePrimitiveStreams();
        demonstrateAdvancedOperations();
        demonstrateParallelStreams();
        demonstrateFunctionalInterfaces();
    }
}
