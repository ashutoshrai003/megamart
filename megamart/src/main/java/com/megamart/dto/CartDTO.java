package com.megamart.dto;

import lombok.Data;
import java.util.List;

@Data
public class CartDTO {

    private Long id;
    private Long userId;
    private List<CartItemDTO> cartItems;
    private Double totalPrice;

    @Data
    public static class CartItemDTO {
        private Long id;
        private Long productId;
        private String productName;
        private String productImage;
        private Double price;
        private Integer quantity;
    }
}
