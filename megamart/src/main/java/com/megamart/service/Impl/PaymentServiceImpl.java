package com.megamart.service.Impl;

import com.megamart.entity.Order;
import com.megamart.entity.OrderStatus;
import com.megamart.entity.Payment;
import com.megamart.exception.OrderNotFoundException;
import com.megamart.repository.OrderRepository;
import com.megamart.repository.PaymentRepository;
import com.megamart.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl
        implements PaymentService {

    private final PaymentRepository
            paymentRepository;
    private final OrderRepository
            orderRepository;

    @Override
    public Payment processPayment(Long orderId,
                                  String paymentMethod,
                                  String transactionId) {

        Order order = orderRepository
                .findById(orderId)
                .orElseThrow(() ->
                        new OrderNotFoundException(
                                "Order not found with id: "
                                        + orderId));

        Payment payment = new Payment();
        payment.setOrder(order);
        payment.setPaymentMethod(paymentMethod);
        payment.setTransactionId(transactionId);
        payment.setAmount(order.getTotalAmount());
        payment.setStatus("SUCCESS");

        order.setPaid(true);
        order.setOrderStatus(
                OrderStatus.CONFIRMED);
        orderRepository.save(order);

        return paymentRepository.save(payment);
    }

    @Override
    public Payment getPaymentByOrderId(
            Long orderId) {
        return paymentRepository
                .findByOrderId(orderId)
                .orElseThrow(() ->
                        new OrderNotFoundException(
                                "Payment not found for order: "
                                        + orderId));
    }

    @Override
    public void updatePaymentStatus(
            Long paymentId, String status) {
        Payment payment = paymentRepository
                .findById(paymentId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Payment not found!"));
        payment.setStatus(status);
        paymentRepository.save(payment);
    }
}
