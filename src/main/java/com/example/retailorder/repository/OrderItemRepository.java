package com.example.retailorder.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.retailorder.model.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

    @Query("""
    SELECT oi.product.name,
           SUM(oi.quantity)
    FROM OrderItem oi
    GROUP BY oi.product.id
    ORDER BY SUM(oi.quantity) DESC
    """)
    List<Object[]> getTopProducts();
}
