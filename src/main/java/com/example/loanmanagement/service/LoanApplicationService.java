package com.example.loanmanagement.service;
import com.example.loanmanagement.model.Customer;
import com.example.loanmanagement.model.LoanApplication;
import com.example.loanmanagement.model.LoanApplication.LoanStatus;
import com.example.loanmanagement.repository.LoanApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class LoanApplicationService {
    @Autowired
    private LoanApplicationRepository repo;

    @Autowired
    private CustomerService customerService;
    public LoanApplication applyForLoan(
            Long customerId,
            Double amount,
            Integer months) {
        Customer customer =
                customerService
                        .getCustomerById(customerId);
        if (amount <= 0) {
            throw new RuntimeException(
                    "Amount positive hona chahiye!"
            );
        }

        if (months <= 0 || months > 360) {
            throw new RuntimeException(
                    "Tenure 1-360 mahine hona chahiye!"
            );
        }
        LoanApplication loan =
                new LoanApplication(
                        customer, amount, months
                );
        return repo.save(loan);
    }
    public LoanApplication approveLoan(
            Long loanId) {

        LoanApplication loan =
                getLoanById(loanId);
        if (loan.getStatus() !=
                LoanStatus.PENDING) {
            throw new RuntimeException(
                    "Sirf PENDING loan approve hota!"
            );
        }
        loan.setStatus(LoanStatus.APPROVED);
        return repo.save(loan);
    }


    public LoanApplication rejectLoan(
            Long loanId) {

        LoanApplication loan =
                getLoanById(loanId);

        if (loan.getStatus() !=
                LoanStatus.PENDING) {
            throw new RuntimeException(
                    "Sirf PENDING loan reject hota!"
            );
        }

        loan.setStatus(LoanStatus.REJECTED);
        return repo.save(loan);
    }


    public LoanApplication getLoanById(
            Long id) {
        return repo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Loan nahi mila: " + id
                        )
                );
    }
    public LoanApplication saveLoan(
            LoanApplication loan) {
        return repo.save(loan);
    }


    public List<LoanApplication>
    getCustomerLoans(Long customerId) {
        return repo.findByCustomerId(customerId);
    }

    public List<LoanApplication> getAllLoans() {
        return repo.findAll();
    }
}