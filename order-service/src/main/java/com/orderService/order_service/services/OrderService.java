package com.orderService.order_service.services;

import com.orderService.order_service.models.Order;
import com.orderService.order_service.repositories.OrderRepository;
import com.orderService.order_service.vo.PaymentVO;
import com.orderService.order_service.vo.ResponseTemplateVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private RestTemplate restTemplate;

    public ResponseTemplateVO saveOrderWithPayment(Order order) {
        // 1. حفظ الطلب في البداية كـ "قيد الانتظار"
        order.setStatus("PENDING");
        Order savedOrder = orderRepository.save(order);

        // 2. تجهيز بيانات الدفع التي سنرسلها لخدمة الدفع
        PaymentVO paymentRequest = new PaymentVO();
        paymentRequest.setOrderId("O" + savedOrder.getId());
        paymentRequest.setCustomerId(savedOrder.getCustomerId());
        paymentRequest.setAmount(savedOrder.getAmount());
        paymentRequest.setPaymentMethod("CARD");

        // 3. الاتصال المتزامن مع خدمة الدفع عبر RestTemplate
        PaymentVO paymentResponse = restTemplate.postForObject(
                "http://PAYMENT-SERVICE/payments", 
                paymentRequest, 
                PaymentVO.class
        );

        // 4. تحديث حالة الطلب بناءً على رد خدمة الدفع
        if (paymentResponse != null && "SUCCESS".equals(paymentResponse.getPaymentStatus())) {
            savedOrder.setStatus("CONFIRMED");
        } else {
            savedOrder.setStatus("CANCELLED");
        }
        orderRepository.save(savedOrder);

        // 5. تجهيز الرد النهائي ليظهر للعميل
        ResponseTemplateVO vo = new ResponseTemplateVO();
        vo.setOrder(savedOrder);
        vo.setPaymentResponse(paymentResponse);
        vo.setMessage("Order created and payment processed successfully!");

        return vo;
    }
}