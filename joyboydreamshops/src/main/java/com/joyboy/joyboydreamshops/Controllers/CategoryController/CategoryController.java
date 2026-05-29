package com.joyboy.joyboydreamshops.Controllers.CategoryController;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.joyboy.joyboydreamshops.Response.ApiResponse;
import com.joyboy.joyboydreamshops.model.Category;
import com.joyboy.joyboydreamshops.service.CategoryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("${api.prefix}/category")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    @GetMapping("/categories/all")
    public ResponseEntity<ApiResponse> getAllCategories(){
        try {
            List<Category> categories = categoryService.getAllCategories();
            return ResponseEntity.ok(ApiResponse.of("Categories retrieved successfully!", categories));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(ApiResponse.of("Failed to retrieve categories!", e.getMessage()));
        }
    }

    @PostMapping("/categories/store")
    public ResponseEntity<ApiResponse> addCategory(@RequestBody Category category){
        try {
            Category savedCategory = categoryService.addCategory(category);
            return ResponseEntity.ok(ApiResponse.of("Category added successfully!", savedCategory));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(ApiResponse.of("Failed to add category!", e.getMessage()));
        }
    }

    @GetMapping("/categories/{id}")
    public ResponseEntity<ApiResponse> getCategoryById(@PathVariable Long id){
        try {
            Category category = categoryService.getCategoryById(id);
            return ResponseEntity.ok(ApiResponse.of("Category retrieved successfully!", category));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(ApiResponse.of("Failed to retrieve category!", e.getMessage()));
        }
    }

    @GetMapping("/categories/name/{name}")
    public ResponseEntity<ApiResponse> getCategoryByName(@PathVariable String name){
        try {
            Category category = categoryService.getCategoryByName(name);
            return ResponseEntity.ok(ApiResponse.of("Category retrieved successfully!", category));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(ApiResponse.of("Failed to retrieve category!", e.getMessage()));
        }
    }

    @DeleteMapping("/categories/delete/{id}")
    public ResponseEntity<ApiResponse> deleteCategory(@PathVariable Long id){
        try {
            categoryService.deleteCategory(id);
            return ResponseEntity.ok(ApiResponse.of("Category deleted successfully!", null));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(ApiResponse.of("Failed to delete category!", e.getMessage()));
        }
    }

    @PutMapping("/categories/update/{id}")
    public ResponseEntity<ApiResponse> updateCategory(@PathVariable Long id, @RequestBody Category category){
        try {
            Category updatedCategory = categoryService.updateCategory(id, category);
            return ResponseEntity.ok(ApiResponse.of("Category updated successfully!", updatedCategory));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(ApiResponse.of("Failed to update category!", e.getMessage()));
        }
    }
}
