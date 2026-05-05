package com.example.loanmanagement.service;
import com.example.loanmanagement.model.Installment;
import com.example.loanmanagement.model.LoanApplication;
import com.example.loanmanagement.model.LoanApplication.LoanStatus;
import com.example.loanmanagement.repository.InstallmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
@Service
public class InstallmentService {
    @Autowired
    private InstallmentRepository repo;
    @Autowired
    private LoanApplicationService loanService;
    public List<Installment> generateSchedule(
            Long loanId) {
        LoanApplication loan =
                loanService.getLoanById(loanId);
        if (loan.getStatus() !=
                LoanStatus.DISBURSED) {
            throw new RuntimeException(
                    "Sirf DISBURSED loan ka " +
                            "schedule banta hai!"
            );
        }
        List<Installment> existing =
                repo.findByLoanId(loanId);
        if (!existing.isEmpty()) {
            throw new RuntimeException(
                    "Schedule pehle se exist karta hai!"
            );
        }
        Double emi = calculateEMI(
                loan.getLoanAmount(),
                loan.getTenureMonths()
        );
        List<Installment> schedule =
                new ArrayList<>();
        LocalDate startDate = LocalDate.now();
        for (int i = 1;
             i <= loan.getTenureMonths();
             i++) {
            LocalDate dueDate =
                    startDate.plusMonths(i);
            Installment installment =
                    new Installment(
                            loan,   // Loan
                            i,      // Number: 1,2,3...
                            dueDate,// Due date
                            emi     // Amount
                    );
            schedule.add(installment);
        }
        return repo.saveAll(schedule);
    }
    private Double calculateEMI(
            Double amount,
            Integer months) {
        Double emi = amount / months;
        return Math.round(emi * 100.0) / 100.0;
    }
    public List<Installment> getSchedule(
            Long loanId) {
        return repo.findByLoanId(loanId);
    }
    public List<Installment> getUnpaid(
            Long loanId) {
        return repo.findByLoanIdAndPaidFlag(
                loanId, false
        );
    }
    public Installment getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Installment nahi mili: "
                                        + id
                        )
                );
    }
    public Installment markAsPaid(Long id) {
        Installment inst = getById(id);
        inst.setPaidFlag(true);
        return repo.save(inst);
    }
}