package com.example.retailorder.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.retailorder.service.ReportService;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService service;

    public ReportController(ReportService service){
        this.service = service;
    }

    // ✅ TOTAL SALES
    @GetMapping("/total-sales")
    public Double totalSales(){
        return service.getTotalSales();
    }

    // ✅ TOP PRODUCTS
    @GetMapping("/top-products")
    public List<Object[]> topProducts(){
        return service.getTopProducts();
    }

    // ✅ CUSTOMER PURCHASES
    @GetMapping("/customer-purchases")
    public List<Object[]> customerPurchases(){
        return service.getCustomerPurchases();
    }
}
