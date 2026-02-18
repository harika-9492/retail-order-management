package com.example.retailorder.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.retailorder.model.Product;
import com.example.retailorder.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo){
        this.repo = repo;
    }

    public Product save(Product p){
        return repo.save(p);
    }

    public List<Product> getAll(){
        return repo.findAll();
    }

    public Product getById(Long id){
        return repo.findById(id).orElse(null);
    }

    public Product update(Long id, Product p){
        Product existing = getById(id);
        if(existing != null){
            existing.setName(p.getName());
            existing.setUnitPrice(p.getUnitPrice());
            existing.setStockQuantity(p.getStockQuantity());
            existing.setBrand(p.getBrand());
            existing.setCategory(p.getCategory());
            return repo.save(existing);
        }
        return null;
    }

    public void delete(Long id){
        repo.deleteById(id);
    }
}
