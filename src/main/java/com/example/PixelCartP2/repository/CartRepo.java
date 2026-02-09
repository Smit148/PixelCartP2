package com.example.PixelCartP2.repository;

import java.util.*;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.PixelCartP2.model.Cart;
import com.example.PixelCartP2.model.User;

public interface CartRepo extends JpaRepository<Cart, Long> {
    List<Cart> findByUser(User user);

    List<Cart> findByUserId(Long userId);
}
