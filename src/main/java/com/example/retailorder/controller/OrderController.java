package com.example.retailorder.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.retailorder.dto.OrderRequestDto;
import com.example.retailorder.model.Order;
import com.example.retailorder.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService s;

    public OrderController(OrderService s){
        this.s = s;
    }

    @PostMapping
    public Order place(@RequestBody OrderRequestDto dto){

        return s.placeOrder(
                dto.getOrder(),
                dto.getItems()
        );
    }
}
