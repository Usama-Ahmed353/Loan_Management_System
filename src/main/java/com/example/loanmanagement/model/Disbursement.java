package com.example.loanmanagement.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(name = "disbursements")
public class Disbursement {
    @Id
    @GeneratedValue(
            strategy = GenerationType.IDENTITY
    )
    private Long id;
    @OneToOne
    @JoinColumn(
            name = "loan_application_id",
            nullable = false
    )
    private LoanApplication loanApplication;
    @Column(nullable = false)
    private Double disbursementAmount;
    @Column(name = "disbursement_id")
    private LocalDateTime disbursementDate;
    public Disbursement() {}
    public Disbursement(
            LoanApplication loan,
            Double amount) {
        this.loanApplication = loan;
        this.disbursementAmount = amount;
        this.disbursementDate =
                LocalDateTime.now();
    }
    public Long getId() { return id; }

    public LoanApplication
    getLoanApplication() {
        return loanApplication;
    }
    public Double getDisbursementAmount() {
        return disbursementAmount;
    }
    public LocalDateTime
    getDisbursementDate() {
        return disbursementDate;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public void setLoanApplication(
            LoanApplication l) {
        this.loanApplication = l;
    }
    public void setDisbursementAmount(
            Double a) {
        this.disbursementAmount = a;
    }
    public void setDisbursementDate(
            LocalDateTime d) {
        this.disbursementDate = d;
    }
}