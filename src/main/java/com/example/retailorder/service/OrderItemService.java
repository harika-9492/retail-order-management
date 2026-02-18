package com.example.retailorder.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.retailorder.model.OrderItem;
import com.example.retailorder.repository.OrderItemRepository;

@Service
public class OrderItemService {

    private final OrderItemRepository repo;

    public OrderItemService(OrderItemRepository repo){
        this.repo = repo;
    }

    public OrderItem save(OrderItem oi){
        return repo.save(oi);
    }

    public List<OrderItem> getAll(){
        return repo.findAll();
    }

    public OrderItem getById(Long id){
        return repo.findById(id).orElse(null);
    }

    public void delete(Long id){
        repo.deleteById(id);
    }
}
