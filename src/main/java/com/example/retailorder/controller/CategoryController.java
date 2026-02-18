package com.example.retailorder.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.retailorder.model.Category;
import com.example.retailorder.service.CategoryService;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    @Autowired CategoryService s;

    @PostMapping
    public Category add(@RequestBody Category c){return s.save(c);}

    @GetMapping
    public List<Category> all(){return s.getAll();}
}
