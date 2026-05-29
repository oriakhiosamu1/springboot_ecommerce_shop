package com.joyboy.joyboydreamshops.Controllers.ProductController;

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

import com.joyboy.joyboydreamshops.Request.AddProductRequest;
import com.joyboy.joyboydreamshops.Request.ProductUpdateRequest;
import com.joyboy.joyboydreamshops.Response.ApiResponse;
import com.joyboy.joyboydreamshops.model.Product;
import com.joyboy.joyboydreamshops.service.ProductService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("${api.prefix}/product")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @GetMapping("/products/all")
    public ResponseEntity<ApiResponse> getAllProducts(){
        List<Product> products = productService.getAllProducts();
        return ResponseEntity.ok(ApiResponse.of("Products retrieved successfully", products));
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<ApiResponse> getProductById(@PathVariable Long id){
        try {
            Product product = productService.getProductById(id);
            return ResponseEntity.ok(ApiResponse.of("Product retrieved successfully", product));
        } catch (Exception e) {
            return ResponseEntity.status(404).body(ApiResponse.of("Product not found", e.getMessage()));
        }
    }

    @PostMapping("/products")
    public ResponseEntity<ApiResponse> createProduct(@RequestBody AddProductRequest product){
        try {
            Product createdProduct = productService.addProduct(product);
            return ResponseEntity.ok(ApiResponse.of("Product created successfully", createdProduct));
        } catch (Exception e) {
            return ResponseEntity.status(400).body(ApiResponse.of("Failed to create product", e.getMessage()));
        }
    }

    @PutMapping("/products/{id}")
    public ResponseEntity<ApiResponse> updateProduct(@RequestBody ProductUpdateRequest product, @PathVariable Long id){
        try {
            Product updatedProduct = productService.updateProduct(id, product);
            return ResponseEntity.ok(ApiResponse.of("Product updated successfully", updatedProduct));
        } catch (Exception e) {
            return ResponseEntity.status(400).body(ApiResponse.of("Failed to update product", e.getMessage()));
        }
    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<ApiResponse> deleteProduct(@PathVariable Long id){
        try {
            productService.deleteProductById(id);
            return ResponseEntity.ok(ApiResponse.of("Product deleted successfully", null));
        } catch (Exception e) {
            return ResponseEntity.status(400).body(ApiResponse.of("Failed to delete product: " + e.getMessage(), null));
        }
    }

    @GetMapping("/products/category/{category}/brand/{brand}")
    public ResponseEntity<ApiResponse> getProductsByCategoryAndBrand(@PathVariable String category, @PathVariable String brand){
        try {
            List<Product> products = productService.getProductsByCategoryAndBrand(category, brand);
            return ResponseEntity.ok(ApiResponse.of("Products retrieved successfully", products));
        } catch (Exception e) {
            return ResponseEntity.status(400).body(ApiResponse.of("Failed to retrieve products: " + e.getMessage(), null));
        }
    }

    @GetMapping("/products/category/{category}")
    public ResponseEntity<ApiResponse> getProductsByCategory(@PathVariable String category){
        try {
            List<Product> products = productService.getProductsByCategory(category);
            return ResponseEntity.ok(ApiResponse.of("Products retrieved successfully", products));
        } catch (Exception e) {
            return ResponseEntity.status(400).body(ApiResponse.of("Failed to retrieve products: " + e.getMessage(), null));
        }
    }  
    
    @GetMapping("/products/brand/{brand}")
    public ResponseEntity<ApiResponse> getProductsByBrand(@PathVariable String brand){
        try {
            List<Product> products = productService.getProductsByBrand(brand);
            return ResponseEntity.ok(ApiResponse.of("Products retrieved successfully", products));
        } catch (Exception e) {
            return ResponseEntity.status(400).body(ApiResponse.of("Failed to retrieve products: " + e.getMessage(), null));
        }
    }

    public ResponseEntity<ApiResponse> getProductByName(@PathVariable String name){
        try {
            List<Product> products = productService.getProductsByName(name);
            return ResponseEntity.ok(ApiResponse.of("Product retrieved successfully", products));
        } catch (Exception e) {
            return ResponseEntity.status(400).body(ApiResponse.of("Failed to retrieve product: " + e.getMessage(), null));
        }
    }

}
