package com.orderService.order_service.controllers;

import com.orderService.order_service.models.Order;
import com.orderService.order_service.services.OrderService;
import com.orderService.order_service.vo.ResponseTemplateVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping
    public ResponseTemplateVO createOrder(@RequestBody Order order) {
        return orderService.saveOrderWithPayment(order);
    }
}