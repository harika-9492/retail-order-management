package com.example.retailorder.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.retailorder.model.Category;

public interface CategoryRepository 
        extends JpaRepository<Category, Long> {
}
