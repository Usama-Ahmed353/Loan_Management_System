package com.example.loanmanagement.controller;
import com.example.loanmanagement.model.LoanApplication;
import com.example.loanmanagement.service.LoanApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
@RestController
@RequestMapping("/api/loans")
public class LoanApplicationController {
    @Autowired
    private LoanApplicationService service;
    @PostMapping("/apply")
    public ResponseEntity<LoanApplication>
    apply(@RequestBody Map<String,
            Object> req) {
        Long customerId = Long.valueOf(
                req.get("customerId").toString()
        );
        Double amount = Double.valueOf(
                req.get("loanAmount").toString()
        );
        Integer months = Integer.valueOf(
                req.get("tenureMonths").toString()
        );
        return ResponseEntity
                .status(201)
                .body(service.applyForLoan(
                        customerId, amount, months
                ));
    }

    @PutMapping("/{id}/approve")
    public ResponseEntity<LoanApplication>
    approve(@PathVariable Long id) {
        return ResponseEntity
                .ok(service.approveLoan(id));
    }
    @PutMapping("/{id}/reject")
    public ResponseEntity<LoanApplication>
    reject(@PathVariable Long id) {
        return ResponseEntity
                .ok(service.rejectLoan(id));
    }

    @GetMapping
    public ResponseEntity<List<LoanApplication>>
    getAll() {
        return ResponseEntity
                .ok(service.getAllLoans());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LoanApplication>
    getOne(@PathVariable Long id) {
        return ResponseEntity
                .ok(service.getLoanById(id));
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<LoanApplication>>
    getCustomerLoans(
            @PathVariable Long customerId) {
        return ResponseEntity
                .ok(service
                        .getCustomerLoans(customerId));
    }
}