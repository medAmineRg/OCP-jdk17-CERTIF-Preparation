package com.example.consumer.app;

import com.example.api.service.MessageService;
import java.util.ServiceLoader;

/**
 * Application that consumes the MessageService
 */
public class MessageApp {
    public void run() {
        // Using ServiceLoader to load service implementation
        ServiceLoader<MessageService> loader = ServiceLoader.load(MessageService.class);

        // Get the first available service implementation
        MessageService service = loader.findFirst()
                .orElseThrow(() -> new RuntimeException("No MessageService implementation found"));

        // Use the service
        System.out.println("Received: " + service.getMessage());
        service.sendMessage("Hello from consumer!");
    }

    public static void main(String[] args) {
        new MessageApp().run();
    }
}
