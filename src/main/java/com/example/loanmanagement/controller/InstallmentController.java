package com.example.loanmanagement.controller;
import com.example.loanmanagement.model.Installment;
import com.example.loanmanagement.service.InstallmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/installments")
public class InstallmentController {
    @Autowired
    private InstallmentService service;
    @PostMapping("/{loanId}/generate")
    public ResponseEntity<List<Installment>>
    generate(@PathVariable Long loanId) {
        return ResponseEntity
                .status(201)
                .body(service
                        .generateSchedule(loanId));
    }

    @GetMapping("/loan/{loanId}")
    public ResponseEntity<List<Installment>>
    getSchedule(
            @PathVariable Long loanId) {
        return ResponseEntity
                .ok(service.getSchedule(loanId));
    }
    @GetMapping("/loan/{loanId}/unpaid")
    public ResponseEntity<List<Installment>>
    getUnpaid(
            @PathVariable Long loanId) {
        return ResponseEntity
                .ok(service.getUnpaid(loanId));
    }
}