package com.example.loanmanagement.repository;

import com.example.loanmanagement.model.Disbursement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface DisbursementRepository
        extends JpaRepository<Disbursement, Long> {
    Optional<Disbursement>
    findByLoanApplicationId(Long loanId);
    boolean existsByLoanApplicationId(
            Long loanId
    );

}