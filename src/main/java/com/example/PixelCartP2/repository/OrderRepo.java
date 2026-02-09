package com.example.PixelCartP2.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.PixelCartP2.model.Order;
import com.example.PixelCartP2.model.enums.orderStatus;

public interface OrderRepo extends JpaRepository<Order, Long> {
    List<Order> findByUserId(Long userId);

    List<Order> findByStatus(orderStatus status);
}
