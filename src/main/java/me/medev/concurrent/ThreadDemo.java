package me.medev.concurrent;

import java.util.concurrent.*;
import java.util.List;
import java.util.ArrayList;

/**
 * Demonstrates different ways of creating and managing threads
 */
public class ThreadDemo {

    // 1. Using Runnable
    static class SimpleTask implements Runnable {
        private final String name;

        SimpleTask(String name) {
            this.name = name;
        }

        @Override
        public void run() {
            System.out.printf("Task %s is running on thread %s%n",
                    name, Thread.currentThread().getName());
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    // 2. Using Callable
    static class CalculationTask implements Callable<Integer> {
        private final int number;

        CalculationTask(int number) {
            this.number = number;
        }

        @Override
        public Integer call() throws Exception {
            System.out.printf("Calculating factorial of %d on thread %s%n",
                    number, Thread.currentThread().getName());
            return factorial(number);
        }

        private int factorial(int n) {
            if (n <= 1)
                return 1;
            return n * factorial(n - 1);
        }
    }

    public static void demonstrateThreads() throws Exception {
        System.out.println("=== Thread Creation and Management ===\n");

        // 1. Basic Thread Creation
        Thread thread1 = new Thread(new SimpleTask("Task-1"));
        thread1.start();
        thread1.join(); // Wait for completion

        // 2. ExecutorService with fixed thread pool
        ExecutorService executor = Executors.newFixedThreadPool(3);
        try {
            // Submit multiple tasks
            List<Future<?>> futures = new ArrayList<>();
            for (int i = 1; i <= 5; i++) {
                futures.add(executor.submit(new SimpleTask("Task-" + i)));
            }

            // Wait for all tasks to complete
            for (Future<?> future : futures) {
                future.get();
            }
        } finally {
            executor.shutdown();
        }

        // 3. ExecutorService with Callable
        ExecutorService calculationExecutor = Executors.newFixedThreadPool(2);
        try {
            // Submit calculation tasks
            List<Future<Integer>> results = new ArrayList<>();
            for (int i = 1; i <= 5; i++) {
                results.add(calculationExecutor.submit(new CalculationTask(i)));
            }

            // Get results
            for (int i = 0; i < results.size(); i++) {
                System.out.printf("Factorial of %d is %d%n",
                        i + 1, results.get(i).get());
            }
        } finally {
            calculationExecutor.shutdown();
        }

        // 4. ScheduledExecutorService
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
        try {
            System.out.println("\nScheduling tasks...");

            // Schedule task with fixed delay
            scheduler.scheduleWithFixedDelay(
                    () -> System.out.println("Periodic task running..."),
                    0, 2, TimeUnit.SECONDS);

            // Let it run for a while
            Thread.sleep(5000);
        } finally {
            scheduler.shutdown();
        }

        // 5. CompletableFuture
        System.out.println("\nDemonstrating CompletableFuture...");

        CompletableFuture<String> future1 = CompletableFuture
                .supplyAsync(() -> "Hello")
                .thenApply(s -> s + " World")
                .thenApply(String::toUpperCase);

        CompletableFuture<String> future2 = CompletableFuture
                .supplyAsync(() -> "Java");

        // Combine results
        String result = future1
                .thenCombine(future2, (s1, s2) -> s1 + " from " + s2)
                .get();

        System.out.println("Combined result: " + result);
    }
}
