package com.example.retailorder.model;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity
@Table(name="customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, unique=true)
    private String customerCode;

    @Column(nullable=false)
    private String firstName;

    @Column(nullable=false)
    private String lastName;

    @Column(nullable=false, unique=true)
    private String email;

    private String phone;
    private String address;
    private String city;
    private String state;
    private String pincode;

    private Boolean isActive=true;

    private LocalDateTime createdAt=LocalDateTime.now();
    private LocalDateTime updatedAt=LocalDateTime.now();

    @PreUpdate
    public void onUpdate(){
        updatedAt=LocalDateTime.now();
    }

    // getters setters omitted for brevity
    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}

    public String getCustomerCode(){return customerCode;}
    public void setCustomerCode(String c){this.customerCode=c;}

    public String getFirstName(){return firstName;}
    public void setFirstName(String f){this.firstName=f;}

    public String getLastName(){return lastName;}
    public void setLastName(String l){this.lastName=l;}

    public String getEmail(){return email;}
    public void setEmail(String e){this.email=e;}
    
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

}
