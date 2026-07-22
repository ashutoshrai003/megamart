package com.megamart.service;

import com.megamart.dto.ProductDTO;
import java.util.List;

public interface ProductService {

    ProductDTO createProduct(
            ProductDTO productDTO);

    ProductDTO getProductById(Long id);

    List<ProductDTO> getAllProducts();

    List<ProductDTO> getProductsByCategory(
            String categoryName);

    List<ProductDTO> searchProducts(String name);

    ProductDTO updateProduct(Long id,
                             ProductDTO productDTO);

    void deleteProduct(Long id);
}
