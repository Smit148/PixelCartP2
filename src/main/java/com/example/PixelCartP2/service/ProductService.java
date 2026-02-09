package com.example.PixelCartP2.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.PixelCartP2.model.Product;
import com.example.PixelCartP2.model.enums.Category;
import com.example.PixelCartP2.repository.ProductRepo;

@Service
public class ProductService {

    private final ProductRepo productRepo;

    public ProductService(ProductRepo productRepo) {
        this.productRepo = productRepo;
    }

    // Get all products
    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

    // Get product by ID
    public Optional<Product> getProductById(Long id) {
        return productRepo.findById(id);
    }

    // Get products by category
    public List<Product> getProductsByCategory(Category category) {
        return productRepo.findByCategory(category);
    }

    // Get product image
    public byte[] getProductImage(Long id) {
        Optional<Product> product = productRepo.findById(id);
        return product.map(Product::getImage).orElse(null);
    }

    // Save or update product
    public Product saveProduct(Product product) {
        return productRepo.save(product);
    }

    // Delete product by ID
    public void deleteProduct(Long id) {
        productRepo.deleteById(id);
    }

    // Search products by name
    public List<Product> searchProductsByName(String name) {
        return productRepo.findByNameContainingIgnoreCase(name);
    }
}
