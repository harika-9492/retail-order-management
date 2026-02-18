package com.example.retailorder.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.retailorder.model.Customer;
import com.example.retailorder.repository.CustomerRepository;

@Service
public class CustomerService {

    private final CustomerRepository repo;

    public CustomerService(CustomerRepository repo){
        this.repo = repo;
    }

    public Customer save(Customer c){
        return repo.save(c);
    }

    public List<Customer> getAll(){
        return repo.findAll();
    }

    public Customer getById(Long id){
        return repo.findById(id).orElse(null);
    }

    public Customer update(Long id, Customer c){
        Customer existing = getById(id);
        if(existing != null){
            existing.setFirstName(c.getFirstName());
            existing.setLastName(c.getLastName());
            existing.setEmail(c.getEmail());
            existing.setPhone(c.getPhone());
            existing.setCity(c.getCity());
            existing.setState(c.getState());
            return repo.save(existing);
        }
        return null;
    }

    public void delete(Long id){
        repo.deleteById(id);
    }
}
