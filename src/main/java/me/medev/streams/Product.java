package me.medev.streams;

import java.util.*;
import java.util.stream.*;
import java.time.LocalDate;
import java.util.function.*;

/**
 * Product class for stream examples
 */
record Product(
        String name,
        String category,
        double price,
        LocalDate expiryDate,
        boolean isInStock) {
    // Factory method for sample data
    public static List<Product> getSampleProducts() {
        return List.of(
                new Product("Apple", "Fruit", 0.50, LocalDate.now().plusDays(7), true),
                new Product("Banana", "Fruit", 0.30, LocalDate.now().plusDays(5), true),
                new Product("Milk", "Dairy", 2.99, LocalDate.now().plusDays(10), true),
                new Product("Cheese", "Dairy", 4.99, LocalDate.now().plusDays(30), true),
                new Product("Bread", "Bakery", 1.99, LocalDate.now().plusDays(2), false),
                new Product("Cake", "Bakery", 9.99, LocalDate.now().plusDays(3), true),
                new Product("Chicken", "Meat", 7.99, LocalDate.now().plusDays(4), true),
                new Product("Beef", "Meat", 12.99, LocalDate.now().plusDays(5), false),
                new Product("Carrot", "Vegetable", 0.75, LocalDate.now().plusDays(8), true),
                new Product("Potato", "Vegetable", 0.90, LocalDate.now().plusDays(20), true));
    }
}
