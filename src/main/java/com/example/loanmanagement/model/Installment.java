package com.example.loanmanagement.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "installments")
public class Installment {

    @Id
    @GeneratedValue(
            strategy = GenerationType.IDENTITY
    )
    private Long id;

    @ManyToOne
    // ↑ Ek Loan ke
    // bohat saare installments!

    @JoinColumn(
            name = "loan_id",
            nullable = false
    )
    private LoanApplication loan;

    @Column(nullable = false)
    private Integer installmentNo;
    // ↑ Installment number: 1,2,3...

    @Column(nullable = false)
    private LocalDate dueDate;
    // ↑ Kab pay karna hai?

    @Column(nullable = false)
    private Double amount;
    // ↑ Kitna pay karna hai?

    @Column(nullable = false)
    private Boolean paidFlag = false;
    // ↑ Pay hua? true/false
    // Default: false (abhi nahi hua)

    // ─────────────────────────
    // CONSTRUCTORS
    // ─────────────────────────
    public Installment() {}

    public Installment(
            LoanApplication loan,
            Integer installmentNo,
            LocalDate dueDate,
            Double amount) {
        this.loan = loan;
        this.installmentNo = installmentNo;
        this.dueDate = dueDate;
        this.amount = amount;
        this.paidFlag = false;
    }

    // ─────────────────────────
    // GETTERS
    // ─────────────────────────
    public Long getId() { return id; }
    public LoanApplication getLoan() {
        return loan;
    }
    public Integer getInstallmentNo() {
        return installmentNo;
    }
    public LocalDate getDueDate() {
        return dueDate;
    }
    public Double getAmount() {
        return amount;
    }
    public Boolean getPaidFlag() {
        return paidFlag;
    }

    // ─────────────────────────
    // SETTERS
    // ─────────────────────────
    public void setId(Long id) {
        this.id = id;
    }
    public void setLoan(LoanApplication l) {
        this.loan = l;
    }
    public void setInstallmentNo(Integer n) {
        this.installmentNo = n;
    }
    public void setDueDate(LocalDate d) {
        this.dueDate = d;
    }
    public void setAmount(Double a) {
        this.amount = a;
    }
    public void setPaidFlag(Boolean p) {
        this.paidFlag = p;
    }
}