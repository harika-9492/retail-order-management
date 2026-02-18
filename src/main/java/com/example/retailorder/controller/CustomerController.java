package com.example.retailorder.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.retailorder.model.Customer;
import com.example.retailorder.service.CustomerService;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @Autowired CustomerService s;

    @PostMapping
    public Customer add(@RequestBody Customer c){return s.save(c);}

    @GetMapping
    public List<Customer> all(){return s.getAll();}
}
