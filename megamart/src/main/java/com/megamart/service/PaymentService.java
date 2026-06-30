package com.megamart.service;

import com.megamart.entity.Payment;

public interface PaymentService {

    Payment processPayment(Long orderId,
                           String paymentMethod,
                           String transactionId);

    Payment getPaymentByOrderId(Long orderId);

    void updatePaymentStatus(Long paymentId,
                             String status);
}
