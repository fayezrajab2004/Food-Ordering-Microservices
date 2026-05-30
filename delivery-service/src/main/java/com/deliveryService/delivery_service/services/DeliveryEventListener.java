package com.deliveryService.delivery_service.services;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class DeliveryEventListener {

    @KafkaListener(topics = "OrderConfirmed", groupId = "delivery-group")
    public void handleOrderConfirmation(String message) {
        System.out.println("\n==================================================");
        System.out.println("[DELIVERY SERVICE] New order notification received!");
        System.out.println("Received Message: " + message);
        System.out.println("Searching for the nearest available driver...");
        System.out.println("==================================================\n");
    }
}