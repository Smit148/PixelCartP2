package com.example.PixelCartP2.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.PixelCartP2.model.Order;
import com.example.PixelCartP2.model.enums.orderStatus;
import com.example.PixelCartP2.repository.OrderRepo;

@Service
public class OrderService {

    private final OrderRepo orderRepo;

    public OrderService(OrderRepo orderRepo) {
        this.orderRepo = orderRepo;
    }

    // Get all orders
    public List<Order> getAllOrders() {
        return orderRepo.findAll();
    }

    // Get order by ID
    public Optional<Order> getOrderById(Long id) {
        return orderRepo.findById(id);
    }

    // Get orders by user ID
    public List<Order> getOrdersByUserId(Long userId) {
        return orderRepo.findByUserId(userId);
    }

    // Place new order
    public Order placeOrder(Order order) {
        // Set default status if not set
        if (order.getStatus() == null) {
            order.setStatus(orderStatus.PENDING);
        }
        return orderRepo.save(order);
    }

    // Update order
    public Order updateOrder(Order order) {
        return orderRepo.save(order);
    }

    // Update order status
    public Order updateOrderStatus(Long orderId, orderStatus status) {
        Optional<Order> orderOpt = orderRepo.findById(orderId);
        if (orderOpt.isPresent()) {
            Order order = orderOpt.get();
            order.setStatus(status);
            return orderRepo.save(order);
        }
        return null;
    }

    // Delete order by ID
    public void deleteOrder(Long id) {
        orderRepo.deleteById(id);
    }

    // Get orders by status
    public List<Order> getOrdersByStatus(orderStatus status) {
        return orderRepo.findByStatus(status);
    }
}
