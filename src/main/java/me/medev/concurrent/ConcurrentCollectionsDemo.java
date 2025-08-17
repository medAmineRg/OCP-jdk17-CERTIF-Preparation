package me.medev.concurrent;

import java.util.*;
import java.util.concurrent.*;
import java.util.stream.Collectors;

/**
 * Demonstrates concurrent collections and parallel streams
 */
public class ConcurrentCollectionsDemo {

    public static void demonstrateCollections() {
        // 1. ConcurrentHashMap
        Map<String, Integer> scores = new ConcurrentHashMap<>();
        scores.put("Player1", 100);
        scores.put("Player2", 200);

        // Thread-safe operations
        scores.computeIfPresent("Player1", (k, v) -> v + 50);
        scores.computeIfAbsent("Player3", k -> 150);

        // Atomic operations
        scores.merge("Player1", 10, Integer::sum);

        System.out.println("Scores: " + scores);

        // 2. CopyOnWriteArrayList
        List<String> players = new CopyOnWriteArrayList<>();
        players.addAll(Arrays.asList("Player1", "Player2", "Player3"));

        // Safe iteration while modifying
        for (String player : players) {
            if (player.equals("Player2")) {
                players.add("Player4");
            }
        }

        System.out.println("Players: " + players);

        // 3. BlockingQueue
        BlockingQueue<String> messageQueue = new ArrayBlockingQueue<>(10);

        // Producer thread
        CompletableFuture.runAsync(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    String message = "Message-" + i;
                    messageQueue.put(message);
                    System.out.println("Produced: " + message);
                    Thread.sleep(100);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        // Consumer thread
        CompletableFuture.runAsync(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    String message = messageQueue.take();
                    System.out.println("Consumed: " + message);
                    Thread.sleep(200);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        // Wait for producer and consumer to finish
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void demonstrateParallelStreams() {
        System.out.println("\n=== Parallel Streams ===\n");

        List<Integer> numbers = new ArrayList<>();
        for (int i = 1; i <= 1000; i++) {
            numbers.add(i);
        }

        // 1. Parallel Stream Processing
        long startTime = System.nanoTime();
        long sum = numbers.parallelStream()
                .mapToLong(i -> i * i)
                .sum();
        long parallelTime = System.nanoTime() - startTime;

        System.out.println("Parallel Sum: " + sum);
        System.out.println("Parallel Time: " + parallelTime + "ns");

        // 2. Parallel Collection Operations
        List<String> words = Arrays.asList(
                "Hello", "World", "Java", "Concurrent", "Programming");

        // Parallel mapping and collecting
        Map<Integer, List<String>> wordsByLength = words.parallelStream()
                .collect(Collectors.groupingByConcurrent(
                        String::length,
                        Collectors.toList()));

        System.out.println("Words grouped by length: " + wordsByLength);

        // 3. Parallel Sorting
        List<Integer> unsorted = new Random()
                .ints(1000, 1, 1000)
                .boxed()
                .collect(Collectors.toList());

        startTime = System.nanoTime();
        unsorted.parallelStream().sorted().collect(Collectors.toList());
        long sortTime = System.nanoTime() - startTime;

        System.out.println("Parallel sort time: " + sortTime + "ns");
    }

    public static void demonstrateAll() {
        demonstrateCollections();
        demonstrateParallelStreams();
    }
}
