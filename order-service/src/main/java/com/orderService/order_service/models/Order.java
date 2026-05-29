package com.orderService.order_service.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "orders") 
@Data 
@NoArgsConstructor 
@AllArgsConstructor 
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerId;
    
    private double amount;
    
    private String status; // حالة الطلب: PENDING, CONFIRMED, CANCELLED
}