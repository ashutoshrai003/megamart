package com.megamart.service.Impl;

import com.megamart.dto.ProductDTO;
import com.megamart.entity.Category;
import com.megamart.entity.Product;
import com.megamart.exception.ProductNotFoundException;
import com.megamart.repository.CategoryRepository;
import com.megamart.repository.ProductRepository;
import com.megamart.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl
        implements ProductService {

    private final ProductRepository
            productRepository;
    private final CategoryRepository
            categoryRepository;
    private final ModelMapper modelMapper;

    @Override
    public ProductDTO createProduct(
            ProductDTO productDTO) {
        Product product = modelMapper
                .map(productDTO, Product.class);

        Category category = categoryRepository
                .findById(productDTO.getCategoryId())
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Category not found!"));

        product.setCategory(category);
        Product saved =
                productRepository.save(product);

        ProductDTO result = modelMapper
                .map(saved, ProductDTO.class);
        result.setCategoryId(
                category.getId());
        result.setCategoryName(
                category.getName());
        return result;
    }

    @Override
    public ProductDTO getProductById(Long id) {
        Product product = productRepository
                .findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Product not found with id: "
                                        + id));

        ProductDTO dto = modelMapper
                .map(product, ProductDTO.class);
        dto.setCategoryId(
                product.getCategory().getId());
        dto.setCategoryName(
                product.getCategory().getName());
        return dto;
    }

    @Override
    public List<ProductDTO> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(product -> {
                    ProductDTO dto = modelMapper
                            .map(product, ProductDTO.class);
                    dto.setCategoryId(
                            product.getCategory().getId());
                    dto.setCategoryName(
                            product.getCategory().getName());
                    return dto;
                })
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductDTO> getProductsByCategory(
            Long categoryId) {
        return productRepository
                .findByCategoryId(categoryId)
                .stream()
                .map(product -> {
                    ProductDTO dto = modelMapper
                            .map(product, ProductDTO.class);
                    dto.setCategoryId(categoryId);
                    return dto;
                })
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductDTO> searchProducts(
            String name) {
        return productRepository
                .findByNameContainingIgnoreCase(name)
                .stream()
                .map(product -> modelMapper
                        .map(product, ProductDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public ProductDTO updateProduct(Long id,
                                    ProductDTO productDTO) {
        Product product = productRepository
                .findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Product not found with id: "
                                        + id));

        product.setName(productDTO.getName());
        product.setDescription(
                productDTO.getDescription());
        product.setPrice(productDTO.getPrice());
        product.setDiscountedPrice(
                productDTO.getDiscountedPrice());
        product.setStock(productDTO.getStock());
        product.setImageUrl(
                productDTO.getImageUrl());
        product.setBrand(productDTO.getBrand());

        Product updated =
                productRepository.save(product);
        return modelMapper
                .map(updated, ProductDTO.class);
    }

    @Override
    public void deleteProduct(Long id) {
        Product product = productRepository
                .findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Product not found with id: "
                                        + id));
        productRepository.delete(product);
    }
}
