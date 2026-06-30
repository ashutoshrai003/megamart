package com.megamart.service.Impl;

import com.megamart.entity.Category;
import com.megamart.exception.ProductNotFoundException;
import com.megamart.repository.CategoryRepository;
import com.megamart.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl
        implements CategoryService {

    private final CategoryRepository
            categoryRepository;

    @Override
    public Category createCategory(
            Category category) {
        return categoryRepository.save(category);
    }

    @Override
    public Category getCategoryById(Long id) {
        return categoryRepository
                .findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Category not found with id: "
                                        + id));
    }

    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public Category updateCategory(Long id,
                                   Category category) {
        Category existing =
                getCategoryById(id);
        existing.setName(category.getName());
        existing.setDescription(
                category.getDescription());
        existing.setImageUrl(
                category.getImageUrl());
        return categoryRepository.save(existing);
    }

    @Override
    public void deleteCategory(Long id) {
        Category category = getCategoryById(id);
        categoryRepository.delete(category);
    }
}
