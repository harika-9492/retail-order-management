package com.example.retailorder.model;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity
@Table(name="products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, unique=true)
    private String productCode;

    @Column(nullable=false)
    private String name;

    @Column(columnDefinition="TEXT")
    private String description;

    @Column(nullable=false)
    private double unitPrice;

    @Column(nullable=false)
    private int stockQuantity;

    @ManyToOne
    @JoinColumn(name="category_id")
    private Category category;

    private String brand;

    private Boolean isActive=true;

    private LocalDateTime createdAt=LocalDateTime.now();
    private LocalDateTime updatedAt=LocalDateTime.now();
    

    @PreUpdate
    public void onUpdate(){
        updatedAt=LocalDateTime.now();
    }

    // getters & setters
    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}

    public String getProductCode(){return productCode;}
    public void setProductCode(String c){this.productCode=c;}

    public String getName(){return name;}
    public void setName(String n){this.name=n;}

    public double getUnitPrice(){return unitPrice;}
    public void setUnitPrice(double p){this.unitPrice=p;}
    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getStockQuantity(){return stockQuantity;}
    public void setStockQuantity(int s){this.stockQuantity=s;}

    public Category getCategory(){return category;}
    public void setCategory(Category c){this.category=c;}
}
