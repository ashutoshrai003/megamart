package com.megamart.controller;

import com.megamart.entity.Category;
import com.megamart.payload.ApiResponse;
import com.megamart.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService
            categoryService;

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<ApiResponse>
    createCategory(
            @RequestBody Category category) {
        return new ResponseEntity<>(
                new ApiResponse(
                        "Category created successfully!",
                        true,
                        categoryService
                                .createCategory(category)),
                HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<ApiResponse>
    getAllCategories() {
        List<Category> categories =
                categoryService.getAllCategories();
        return ResponseEntity.ok(
                new ApiResponse(
                        "Categories fetched successfully!",
                        true,
                        categories));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse>
    getCategoryById(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                new ApiResponse(
                        "Category fetched successfully!",
                        true,
                        categoryService
                                .getCategoryById(id)));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<ApiResponse>
    updateCategory(
            @PathVariable Long id,
            @RequestBody Category category) {
        return ResponseEntity.ok(
                new ApiResponse(
                        "Category updated successfully!",
                        true,
                        categoryService
                                .updateCategory(id, category)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<ApiResponse>
    deleteCategory(
            @PathVariable Long id) {
        categoryService.deleteCategory(id);
        return ResponseEntity.ok(
                new ApiResponse(
                        "Category deleted successfully!",
                        true));
    }
}
