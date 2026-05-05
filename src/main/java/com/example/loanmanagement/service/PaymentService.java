package com.example.loanmanagement.service;
import com.example.loanmanagement.model.Installment;
import com.example.loanmanagement.model.Payment;
import com.example.loanmanagement.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service
public class PaymentService {
    @Autowired
    private PaymentRepository repo;
    @Autowired
    private InstallmentService installmentService;
    @Transactional
    public Payment makePayment(
            Long installmentId,
            Double amount,
            String paymentMethod) {
        Installment installment =
                installmentService
                        .getById(installmentId);
        if (installment.getPaidFlag()) {
            throw new RuntimeException(
                    "Ye installment pehle se " +
                            "pay ho gayi hai!"
            );
        }
        if (amount <= 0) {
            throw new RuntimeException(
                    "Amount positive hona chahiye!"
            );
        }
        if (amount > installment.getAmount()) {
            throw new RuntimeException(
                    "Amount installment se " +
                            "zyada nahi ho sakti!" +
                            " Due: " +
                            installment.getAmount()
            );
        }
        Payment payment = new Payment(
                installment,
                amount,
                paymentMethod
        );
        Payment saved = repo.save(payment);
        if (amount.compareTo(
                installment.getAmount()) == 0) {
            installmentService
                    .markAsPaid(installmentId);
        }

        return saved;
    }
    public List<Payment> getInstallmentPayments(
            Long installmentId) {
        return repo.findByInstallmentId(
                installmentId
        );
    }
    public List<Payment> getLoanPayments(
            Long loanId) {
        return repo.findByInstallmentLoanId(
                loanId
        );
    }
    public List<Payment> getAllPayments() {
        return repo.findAll();
    }
    public Double getTotalPaid(Long loanId) {
        List<Payment> payments =
                getLoanPayments(loanId);
        return payments.stream()
                .mapToDouble(Payment::getAmountPaid)
                .sum();
    }
}