package com.megamart.dto;

import com.megamart.entity.OrderStatus;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrderDTO {

    private Long id;
    private Long userId;
    private List<OrderItemDTO> orderItems;
    private OrderStatus orderStatus;
    private Double totalAmount;
    private String shippingAddress;
    private String paymentMethod;
    private boolean isPaid;
    private LocalDateTime orderDate;

    @Data
    public static class OrderItemDTO {
        private Long id;
        private Long productId;
        private String productName;
        private Double price;
        private Integer quantity;
    }
}
