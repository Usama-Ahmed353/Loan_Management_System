package com.example.loanmanagement.repository;
import com.example.loanmanagement.model.LoanApplication;
import com.example.loanmanagement.model.LoanApplication.LoanStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface LoanApplicationRepository
        extends JpaRepository<LoanApplication, Long> {
    List<LoanApplication> findByCustomerId(
            Long customerId
    );
    List<LoanApplication> findByStatus(
            LoanStatus status
    );
}