package com.example.retailorder.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.retailorder.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

    @Query("SELECT SUM(o.totalAmount) FROM Order o")
    Double getTotalSales();

    @Query("""
    SELECT o.customer.firstName,
           o.customer.lastName,
           SUM(o.totalAmount)
    FROM Order o
    GROUP BY o.customer.id
    """)
    List<Object[]> getCustomerPurchases();
}
