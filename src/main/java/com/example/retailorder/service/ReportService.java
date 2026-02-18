package com.example.retailorder.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.retailorder.repository.OrderItemRepository;
import com.example.retailorder.repository.OrderRepository;

@Service
public class ReportService {

    private final OrderRepository orderRepo;
    private final OrderItemRepository orderItemRepo;

    public ReportService(OrderRepository orderRepo,
                         OrderItemRepository orderItemRepo) {
        this.orderRepo = orderRepo;
        this.orderItemRepo = orderItemRepo;
    }

    // ✅ TOTAL SALES
    public Double getTotalSales() {
        Double total = orderRepo.getTotalSales();
        return total != null ? total : 0.0;
    }

    // ✅ TOP PRODUCTS
    public List<Object[]> getTopProducts() {
        return orderItemRepo.getTopProducts();
    }

    // ✅ CUSTOMER PURCHASES
    public List<Object[]> getCustomerPurchases() {
        return orderRepo.getCustomerPurchases();
    }
}
