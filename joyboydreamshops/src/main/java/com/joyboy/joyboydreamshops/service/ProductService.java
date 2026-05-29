package com.joyboy.joyboydreamshops.service;

import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.joyboy.joyboydreamshops.Repository.CategoryRepository;
import com.joyboy.joyboydreamshops.Repository.IProductRepository;
import com.joyboy.joyboydreamshops.Repository.ImageRepository;
import com.joyboy.joyboydreamshops.Repository.ProductRepository;
import com.joyboy.joyboydreamshops.Request.AddProductRequest;
import com.joyboy.joyboydreamshops.Request.ProductUpdateRequest;
import com.joyboy.joyboydreamshops.model.Category;
import com.joyboy.joyboydreamshops.model.Image;
import com.joyboy.joyboydreamshops.model.Product;

import lombok.RequiredArgsConstructor;

import com.joyboy.joyboydreamshops.DTO.ProductDTO;
import com.joyboy.joyboydreamshops.Exception.ProductNotFoundException;


@Service
@RequiredArgsConstructor
public class ProductService implements IProductRepository {

    @Autowired
    private ProductRepository productRepository;
    private ImageRepository imageRepository;

    @Autowired
    private CategoryRepository categoryRepository;
    private final ModelMapper modelMapper;

    @Override
    public Product addProduct(AddProductRequest product) {
        Category category = Optional.ofNullable(categoryRepository.findByName(product.getCategory().getName())).orElseGet(()-> {
            Category newcategory = new Category(product.getCategory().getName());
            return categoryRepository.save(newcategory);
        });

        product.setCategory(category);

        return productRepository.save(createProduct(product, category));
    }

    private Product createProduct(AddProductRequest product, Category category){
        return new Product(product.getName(), product.getBrand(), product.getPrice(), product.getDescription(), product.getInventory(), category);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product getProductById(Long id) {
        return productRepository.findById(id).orElseThrow(()-> new ProductNotFoundException("Product Not Found!"));
    }

    @Override
    public void deleteProductById(Long id) {
        productRepository.findById(id).ifPresentOrElse(productRepository::delete, () -> { throw new ProductNotFoundException("Product with id: " + id + " not found!"); });
    }

    @Override
    public Product updateProduct(Long id, ProductUpdateRequest request) {
        
        return productRepository.findById(id)
            .map(existingProduct -> updateExistingProduct(existingProduct, request))
            .map(productRepository :: save)
            .orElseThrow(()-> new ProductNotFoundException("Product with id: " + id + " not found!"));
    }

    private Product updateExistingProduct(Product existingProduct, ProductUpdateRequest request){
        existingProduct.setBrand(request.getBrand());
        existingProduct.setDescription(request.getDescription());
        existingProduct.setInventory(request.getInventory());
        existingProduct.setPrice(request.getPrice());
        existingProduct.setName(request.getName());

        Category category = categoryRepository.findByName(request.getCategory().getName());
        existingProduct.setCategory(category);

        return existingProduct;
    }

    @Override
    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategoryName(category);
    }

    @Override
    public List<Product> getProductsByBrand(String brand) {
        return productRepository.findByBrand(brand);
    }

    @Override
    public List<Product> getProductsByCategoryAndBrand(String category, String brand) {
        return productRepository.findByCategoryNameAndBrand(category, brand);
    }

    @Override
    public List<Product> getProductsByName(String name) {
        return productRepository.findByName(name);
    }

    @Override
    public Long countProductByBrandAndName(String brand, String name) {
        return productRepository.countByBrandAndName(brand, name);
    }

    // public ProductDTO convertToDTO(Product product){
    //     ProductDTO productDto = modelMapper.map(product, ProductDTO.class);
    //     List<Image> images = imageRepository.findByProductId(product.getId());
    //     productDto.setImages(images);
    //     return productDto;
    // }

}
