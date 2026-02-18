package com.example.retailorder.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.retailorder.model.Product;
import com.example.retailorder.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired ProductService s;

    @PostMapping
    public Product add(@RequestBody Product p){return s.save(p);}

    @GetMapping
    public List<Product> all(){return s.getAll();}
}
