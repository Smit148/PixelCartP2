package com.example.PixelCartP2.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.PixelCartP2.model.Address;

public interface AddressRepo extends JpaRepository<Address, Long> {
    List<Address> findByUserId(Long userId);
}
