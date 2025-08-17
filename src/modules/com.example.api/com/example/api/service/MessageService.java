package com.example.api.service;

/**
 * Service interface that defines the messaging contract
 */
public interface MessageService {
    String getMessage();

    void sendMessage(String message);
}
