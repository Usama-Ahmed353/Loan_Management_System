package com.example.loanmanagement.service;

import com.example.loanmanagement.model.Disbursement;
import com.example.loanmanagement.model.LoanApplication;
import com.example.loanmanagement.model.LoanApplication.LoanStatus;
import com.example.loanmanagement.repository.DisbursementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DisbursementService {

    @Autowired
    private DisbursementRepository repo;

    @Autowired
    private LoanApplicationService loanService;


    public Disbursement disburseLoan(
            Long loanId) {


        LoanApplication loan =
                loanService.getLoanById(loanId);

        if (loan.getStatus() !=
                LoanStatus.APPROVED) {
            throw new RuntimeException(
                    "Sirf APPROVED loan disburse hota!"
                            + " Current status: "
                            + loan.getStatus()
            );
        }

        if (repo.existsByLoanApplicationId(
                loanId)) {
            throw new RuntimeException(
                    "Ye loan pehle se disburse ho gaya!"
            );
        }

        Disbursement disbursement =
                new Disbursement(
                        loan,
                        loan.getLoanAmount()
                );

        loan.setStatus(LoanStatus.DISBURSED);
        loanService.saveLoan(loan);

        return repo.save(disbursement);
    }


    public List<Disbursement> getAllDisbursements() {
        return repo.findAll();
    }


    public Disbursement getDisbursementByLoan(
            Long loanId) {
        return repo.findByLoanApplicationId(
                loanId
        ).orElseThrow(() ->
                new RuntimeException(
                        "Disbursement nahi mila!"
                )
        );
    }
}