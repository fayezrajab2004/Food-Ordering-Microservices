package com.orderService.order_service.vo;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentVO {
    private Long paymentId;
    private String orderId;
    private String customerId;
    private double amount;
    private String paymentMethod;
    private String paymentStatus;
    private LocalDateTime transactionDate;
}