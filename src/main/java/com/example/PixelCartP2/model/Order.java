package com.example.PixelCartP2.model;

import java.time.LocalDateTime;

import com.example.PixelCartP2.model.enums.orderStatus;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private orderStatus status;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "p_id")
    private Product product;

    private LocalDateTime orderAt;

    private int quantity;

    @ManyToOne
    @JoinColumn(name = "add_id")
    private Address address;

    public Order() {
        this.quantity = 1;
        this.orderAt = LocalDateTime.now();
        this.status = orderStatus.PENDING;
    }

}
