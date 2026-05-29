package com.paymentservice.payment_service.controllers;

import com.paymentservice.payment_service.models.Payment;
import com.paymentservice.payment_service.services.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    // مسار لإنشاء عملية دفع جديدة: POST /payments
    @PostMapping
    public Payment processPayment(@RequestBody Payment payment) {
        return paymentService.processPayment(payment);
    }

    // مسار لجلب وعرض عملية دفع محددة: GET /payments/{paymentId}
    @GetMapping("/{paymentId}")
    public Payment getPayment(@PathVariable Long paymentId) {
        return paymentService.getPaymentById(paymentId);
    }
}