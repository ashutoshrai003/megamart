
package com.megamart.controller;

import com.megamart.dto.ProductDTO;
import com.megamart.payload.ApiResponse;
import com.megamart.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<ApiResponse>
    createProduct(
            @RequestBody ProductDTO productDTO) {
        return new ResponseEntity<>(
                new ApiResponse(
                        "Product created successfully!",
                        true,
                        productService
                                .createProduct(productDTO)),
                HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<ApiResponse>
    getAllProducts() {
        List<ProductDTO> products =
                productService.getAllProducts();
        return ResponseEntity.ok(
                new ApiResponse(
                        "Products fetched successfully!",
                        true,
                        products));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse>
    getProductById(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                new ApiResponse(
                        "Product fetched successfully!",
                        true,
                        productService
                                .getProductById(id)));
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<ApiResponse>
    getProductsByCategory(
            @PathVariable Long categoryId) {
        return ResponseEntity.ok(
                new ApiResponse(
                        "Products fetched successfully!",
                        true,
                        productService
                                .getProductsByCategory(
                                        categoryId)));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse>
    searchProducts(
            @RequestParam String name) {
        return ResponseEntity.ok(
                new ApiResponse(
                        "Products fetched successfully!",
                        true,
                        productService
                                .searchProducts(name)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<ApiResponse>
    updateProduct(
            @PathVariable Long id,
            @RequestBody ProductDTO productDTO) {
        return ResponseEntity.ok(
                new ApiResponse(
                        "Product updated successfully!",
                        true,
                        productService
                                .updateProduct(id, productDTO)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<ApiResponse>
    deleteProduct(
            @PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.ok(
                new ApiResponse(
                        "Product deleted successfully!",
                        true));
    }
}