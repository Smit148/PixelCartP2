package com.example.PixelCartP2.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.PixelCartP2.model.Cart;
import com.example.PixelCartP2.repository.CartRepo;

@Service
public class CartService {

    private final CartRepo cartRepo;

    public CartService(CartRepo cartRepo) {
        this.cartRepo = cartRepo;
    }

    // Get all cart items
    public List<Cart> getAllCartItems() {
        return cartRepo.findAll();
    }

    // Get cart item by ID
    public Optional<Cart> getCartItemById(Long id) {
        return cartRepo.findById(id);
    }

    // Get cart items by user ID
    public List<Cart> getCartItemsByUserId(Long userId) {
        return cartRepo.findByUserId(userId);
    }

    // Add item to cart
    public Cart addToCart(Cart cart) {
        return cartRepo.save(cart);
    }

    // Update cart item
    public Cart updateCartItem(Cart cart) {
        return cartRepo.save(cart);
    }

    // Delete cart item by ID
    public void deleteCartItem(Long id) {
        cartRepo.deleteById(id);
    }

    // Clear cart for a user
    public void clearCartByUserId(Long userId) {
        List<Cart> userCartItems = cartRepo.findByUserId(userId);
        cartRepo.deleteAll(userCartItems);
    }

    // Calculate total price for user's cart
    public double calculateCartTotal(Long userId) {
        List<Cart> cartItems = cartRepo.findByUserId(userId);
        return cartItems.stream()
                .mapToDouble(item -> item.getProduct().getDiscountPrice() * item.getQuantity())
                .sum();
    }
}
