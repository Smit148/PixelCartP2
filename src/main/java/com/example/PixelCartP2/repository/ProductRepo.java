package com.example.PixelCartP2.repository;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.PixelCartP2.model.Product;
import com.example.PixelCartP2.model.enums.Category;

public interface ProductRepo extends JpaRepository<Product, Long> {

    List<Product> findByCategory(Category category);

    List<Product> findByNameContainingIgnoreCase(String name);

}
