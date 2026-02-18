package com.example.retailorder.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.retailorder.model.Product;

public interface ProductRepository 
        extends JpaRepository<Product, Long> {

    // optional useful method
    List<Product> findByIsActiveTrue();
}
