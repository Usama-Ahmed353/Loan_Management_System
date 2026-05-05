package com.example.loanmanagement.controller;
import com.example.loanmanagement.model.Payment;
import com.example.loanmanagement.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
@RestController
@RequestMapping("/api/payments")
public class PaymentController {
    @Autowired
    private PaymentService service;
    @PostMapping
    public ResponseEntity<Payment>
    makePayment(
            @RequestBody
            Map<String, Object> req) {

        Long installmentId = Long.valueOf(
                req.get("installmentId").toString()
        );
        Double amount = Double.valueOf(
                req.get("amount").toString()
        );
        String method = req
                .get("paymentMethod").toString();
        return ResponseEntity
                .status(201)
                .body(service.makePayment(
                        installmentId,
                        amount,
                        method
                ));
    }
    @GetMapping
    public ResponseEntity<List<Payment>>
    getAll() {
        return ResponseEntity.ok(
                service.getAllPayments()
        );
    }
    @GetMapping("/loan/{loanId}")
    public ResponseEntity<List<Payment>>
    getLoanPayments(
            @PathVariable Long loanId) {
        return ResponseEntity.ok(
                service.getLoanPayments(loanId)
        );
    }
    @GetMapping("/loan/{loanId}/total")
    public ResponseEntity<Map<String, Double>>
    getTotalPaid(
            @PathVariable Long loanId) {
        Double total =
                service.getTotalPaid(loanId);
        return ResponseEntity.ok(
                Map.of("totalPaid", total)
        );
    }
    @GetMapping("/installment/{id}")
    public ResponseEntity<List<Payment>>
    getInstallmentPayments(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                service.getInstallmentPayments(id)
        );
    }
}