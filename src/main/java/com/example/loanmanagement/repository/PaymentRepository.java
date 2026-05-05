package com.example.loanmanagement.repository;
import com.example.loanmanagement.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface PaymentRepository
        extends JpaRepository<Payment, Long> {
    List<Payment> findByInstallmentId(
            Long installmentId
    );
    List<Payment> findByInstallmentLoanId(
            Long loanId
    );
}