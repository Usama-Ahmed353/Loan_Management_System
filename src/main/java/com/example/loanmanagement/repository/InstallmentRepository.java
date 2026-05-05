package com.example.loanmanagement.repository;
import com.example.loanmanagement.model.Installment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface InstallmentRepository
        extends JpaRepository<Installment, Long> {
    List<Installment> findByLoanId(Long loanId);
    List<Installment> findByLoanIdAndPaidFlag(
            Long loanId,
            Boolean paidFlag
    );
}