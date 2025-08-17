package com.example.provider.service;

import com.example.api.service.MessageService;

/**
 * Simple implementation of the MessageService
 */
public class SimpleMessageService implements MessageService {
    @Override
    public String getMessage() {
        return "Hello from Simple Message Service!";
    }

    @Override
    public void sendMessage(String message) {
        System.out.println("Sending message: " + message);
    }
}
