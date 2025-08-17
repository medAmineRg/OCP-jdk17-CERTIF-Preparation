package com.example.reflection;

import com.example.consumer.app.MessageApp;
import java.lang.reflect.Method;

/**
 * Demonstrates reflection usage with modules
 */
public class ReflectionDemo {
    public void demonstrateReflection() {
        try {
            // Get class using reflection
            Class<?> appClass = MessageApp.class;

            // Create instance using reflection
            Object app = appClass.getDeclaredConstructor().newInstance();

            // Get and invoke method using reflection
            Method runMethod = appClass.getDeclaredMethod("run");
            runMethod.invoke(app);

        } catch (ReflectiveOperationException e) {
            System.err.println("Reflection failed: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new ReflectionDemo().demonstrateReflection();
    }
}
