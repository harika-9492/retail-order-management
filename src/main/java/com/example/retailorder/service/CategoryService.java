package com.example.retailorder.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.retailorder.model.Category;
import com.example.retailorder.repository.CategoryRepository;

@Service
public class CategoryService {

    private final CategoryRepository repo;

    public CategoryService(CategoryRepository repo){
        this.repo = repo;
    }

    public Category save(Category c){
        return repo.save(c);
    }

    public List<Category> getAll(){
        return repo.findAll();
    }

    public Category getById(Long id){
        return repo.findById(id).orElse(null);
    }

    public Category update(Long id, Category c){
        Category existing = getById(id);
        if(existing != null){
            existing.setName(c.getName());
            existing.setDescription(c.getDescription());
            existing.setIsActive(c.getIsActive());
            return repo.save(existing);
        }
        return null;
    }

    public void delete(Long id){
        repo.deleteById(id);
    }
}
