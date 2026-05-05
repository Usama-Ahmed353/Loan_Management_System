package com.example.loanmanagement.controller;

import com.example.loanmanagement.model.Disbursement;
import com.example.loanmanagement.service.DisbursementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/disbursements")
public class DisbursementController {

    @Autowired
    private DisbursementService service;

    @PostMapping("/{loanId}/disburse")
    public ResponseEntity<Disbursement>
    disburse(@PathVariable Long loanId) {
        return ResponseEntity
                .status(201)
                .body(service.disburseLoan(loanId));
    }

    @GetMapping
    public ResponseEntity<List<Disbursement>>
    getAll() {
        return ResponseEntity
                .ok(service.getAllDisbursements());
    }

    @GetMapping("/loan/{loanId}")
    public ResponseEntity<Disbursement>
    getByLoan(
            @PathVariable Long loanId) {
        return ResponseEntity
                .ok(service
                        .getDisbursementByLoan(loanId));
    }
}