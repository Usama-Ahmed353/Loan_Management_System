package com.example.loanmanagement.controller;
import com.example.loanmanagement.model.Customer;
import com.example.loanmanagement.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    @Autowired
    private CustomerService service;
    @PostMapping
    public ResponseEntity<Customer>
    create(@RequestBody Customer c) {
        return ResponseEntity
                .status(201)
                .body(service.createCustomer(c));
    }
    @GetMapping
    public ResponseEntity<List<Customer>>
    getAll() {
        return ResponseEntity
                .ok(service.getAllCustomers());
    }
    @GetMapping("/{id}")
    public ResponseEntity<Customer>
    getOne(@PathVariable Long id) {
        return ResponseEntity
                .ok(service.getCustomerById(id));
    }
    @PutMapping("/{id}")
    public ResponseEntity<Customer>
    update(@PathVariable Long id,
           @RequestBody Customer c) {
        return ResponseEntity
                .ok(service.updateCustomer(id, c));
    }
}