package com.orderService.order_service.vo;

import com.orderService.order_service.models.Order;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResponseTemplateVO {
    private Order order;
    private PaymentVO paymentResponse;
    private String message;
}