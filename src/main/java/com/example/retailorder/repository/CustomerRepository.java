package com.example.retailorder.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.retailorder.model.Customer;

public interface CustomerRepository 
        extends JpaRepository<Customer, Long> {
}