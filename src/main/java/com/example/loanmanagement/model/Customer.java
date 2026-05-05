package com.example.loanmanagement.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "customers")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String name;
    @Column(unique = true, nullable = false)
    private String cnic;
    @Column(nullable = false)
    private String phone;
    private String address;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    public Customer() {}

    public Customer(String name,
                    String cnic,
                    String phone,
                    String address) {
        this.name = name;
        this.cnic = cnic;
        this.phone = phone;
        this.address = address;
        this.createdAt = LocalDateTime.now();
    }
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getCnic() { return cnic; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public void setId(Long id) { this.id = id; }
    public void setName(String name) {
        this.name = name;
    }
    public void setCnic(String cnic) {
        this.cnic = cnic;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public void setCreatedAt(LocalDateTime t) {
        this.createdAt = t;
    }
}