package com.megamart.controller;

import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/payment")
@CrossOrigin(origins = "*")
public class PaymentController {

    @Value("${razorpay.key.id}")
    private String keyId;

    @Value("${razorpay.key.secret}")
    private String keySecret;

    @PostMapping("/create-order")
    public ResponseEntity<?> createOrder(
            @RequestBody Map<String, Object> data) {
        try {
            System.out.println("=== PAYMENT DEBUG ===");
            System.out.println("Key ID: " + keyId);
            System.out.println("Amount: " + data.get("amount"));

            int amount = Integer.parseInt(
                    data.get("amount").toString());

            RazorpayClient client =
                    new RazorpayClient(keyId, keySecret);

            JSONObject orderRequest = new JSONObject();
            orderRequest.put("amount", amount * 100);
            orderRequest.put("currency", "INR");
            orderRequest.put("receipt",
                    "rcpt_" + System.currentTimeMillis());

            Order order = client.orders.create(orderRequest);

            Map<String, Object> response = new HashMap<>();
            response.put("orderId",
                    order.get("id").toString());
            response.put("amount", amount);
            response.put("keyId", keyId);
            response.put("currency", "INR");

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            System.out.println("=== ERROR ===");
            System.out.println(e.getMessage());
            e.printStackTrace();
            Map<String, String> err = new HashMap<>();
            err.put("error", e.getMessage());
            return ResponseEntity.status(500).body(err);
        }
    }

    @PostMapping("/verify")
    public ResponseEntity<?> verifyPayment(
            @RequestBody Map<String, String> data) {
        Map<String, String> response = new HashMap<>();
        response.put("status", "success");
        response.put("paymentId",
                data.get("razorpay_payment_id"));
        return ResponseEntity.ok(response);
    }
}