package com.example.PixelCartP2.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.PixelCartP2.model.User;

public interface UserRepo extends JpaRepository<User, Long> {

    java.util.Optional<User> findByName(String name);

}
