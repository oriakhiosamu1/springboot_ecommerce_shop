package com.joyboy.joyboydreamshops.Repository;

import java.util.List;

import com.joyboy.joyboydreamshops.Request.AddProductRequest;
import com.joyboy.joyboydreamshops.Request.ProductUpdateRequest;
import com.joyboy.joyboydreamshops.model.Product;

public interface IProductRepository {
    Product addProduct(AddProductRequest product);
    List<Product> getAllProducts();
    Product getProductById(Long id);
    void deleteProductById(Long id);
    Product updateProduct(Long id, ProductUpdateRequest product);

    List<Product> getProductsByCategory(String category);
    List<Product> getProductsByBrand(String brand);
    List<Product> getProductsByCategoryAndBrand(String category, String brand);
    List<Product> getProductsByName(String name);

    Long countProductByBrandAndName(String brand, String name);
}
