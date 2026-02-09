package com.example.PixelCartP2.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.PixelCartP2.model.Address;
import com.example.PixelCartP2.repository.AddressRepo;

@Service
public class AddressService {

    private final AddressRepo addressRepo;

    public AddressService(AddressRepo addressRepo) {
        this.addressRepo = addressRepo;
    }

    // Get all addresses
    public List<Address> getAllAddresses() {
        return addressRepo.findAll();
    }

    // Get address by ID
    public Optional<Address> getAddressById(Long id) {
        return addressRepo.findById(id);
    }

    // Get addresses by user ID
    public List<Address> getAddressesByUserId(Long userId) {
        return addressRepo.findByUserId(userId);
    }

    // Save or update address
    public Address saveAddress(Address address) {
        return addressRepo.save(address);
    }

    // Delete address by ID
    public void deleteAddress(Long id) {
        addressRepo.deleteById(id);
    }
}
