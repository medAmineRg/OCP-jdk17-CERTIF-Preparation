package me.medev.concurrent;

import java.util.concurrent.ThreadLocalRandom;

/**
 * Simulates a bank account to demonstrate thread safety
 */
public class BankAccount {
    private double balance;
    private final Object lockObject = new Object();
    private static final int DELAY = 100;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    // Synchronized method approach
    public synchronized double getBalance() {
        return balance;
    }

    // Synchronized block approach
    public void deposit(double amount) {
        synchronized (lockObject) {
            // Simulate some processing time
            try {
                Thread.sleep(DELAY);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            balance += amount;
        }
    }

    // Using synchronized block with validation
    public boolean withdraw(double amount) {
        synchronized (lockObject) {
            if (balance >= amount) {
                // Simulate some processing time
                try {
                    Thread.sleep(DELAY);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return false;
                }

                balance -= amount;
                return true;
            }
            return false;
        }
    }

    // Simulates a transfer between accounts
    public static boolean transfer(BankAccount from, BankAccount to, double amount) {
        // Always acquire locks in the same order to prevent deadlocks
        BankAccount first = from.hashCode() < to.hashCode() ? from : to;
        BankAccount second = first == from ? to : from;

        synchronized (first) {
            synchronized (second) {
                if (from.withdraw(amount)) {
                    to.deposit(amount);
                    return true;
                }
                return false;
            }
        }
    }
}
