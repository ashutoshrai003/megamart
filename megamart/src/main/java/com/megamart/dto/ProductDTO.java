package com.megamart.dto;

import lombok.Data;

@Data
public class ProductDTO {

    private Long id;
    private String name;
    private String description;
    private Double price;
    private Double discountedPrice;
    private Integer stock;
    private String imageUrl;
    private String brand;
    private Double rating;
    private Long categoryId;
    private String categoryName;
}
