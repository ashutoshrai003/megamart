package com.megamart.controller;

import com.megamart.payload.ApiResponse;
import com.megamart.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/{orderId}")
    public ResponseEntity<ApiResponse>
    processPayment(
            @PathVariable Long orderId,
            @RequestParam String paymentMethod,
            @RequestParam String transactionId) {
        return new ResponseEntity<>(
                new ApiResponse(
                        "Payment processed successfully!",
                        true,
                        paymentService.processPayment(
                                orderId,
                                paymentMethod,
                                transactionId)),
                HttpStatus.CREATED);
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<ApiResponse>
    getPaymentByOrder(
            @PathVariable Long orderId) {
        return ResponseEntity.ok(
                new ApiResponse(
                        "Payment fetched successfully!",
                        true,
                        paymentService
                                .getPaymentByOrderId(orderId)));
    }

    @PutMapping("/{paymentId}/status")
    public ResponseEntity<ApiResponse>
    updatePaymentStatus(
            @PathVariable Long paymentId,
            @RequestParam String status) {
        paymentService.updatePaymentStatus(
                paymentId, status);
        return ResponseEntity.ok(
                new ApiResponse(
                        "Payment status updated!",
                        true));
    }
}
