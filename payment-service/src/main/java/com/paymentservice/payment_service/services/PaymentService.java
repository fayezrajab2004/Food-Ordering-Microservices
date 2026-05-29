package com.paymentservice.payment_service.services;

import com.paymentservice.payment_service.models.Payment;
import com.paymentservice.payment_service.repositories.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    public Payment processPayment(Payment payment) {
        payment.setPaymentStatus("SUCCESS");
        payment.setTransactionDate(LocalDateTime.now());
        return paymentRepository.save(payment);
    }

    public Payment getPaymentById(Long paymentId) {
        // إرجاع تفاصيل الدفع أو null في حال عدم العثور عليها
        return paymentRepository.findById(paymentId).orElse(null);
    }
}