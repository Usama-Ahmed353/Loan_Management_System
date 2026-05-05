package com.example.loanmanagement.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(name = "loan_applications")
public class LoanApplication {
    @Id
    @GeneratedValue(
            strategy = GenerationType.IDENTITY
    )
    private Long id;
    @ManyToOne
    @JoinColumn(
            name = "customer_id",
            nullable = false
    )
    private Customer customer;
    @Column(nullable = false)
    private Double loanAmount;
    @Column(nullable = false)
    private Integer tenureMonths;
    @Enumerated(EnumType.STRING)
    private LoanStatus status;
    @Column(name = "created_date")
    private LocalDateTime createdDate;
    public enum LoanStatus {
        PENDING,
        APPROVED,
        REJECTED,
        DISBURSED
    }
    public LoanApplication() {}
    public LoanApplication(
            Customer customer,
            Double loanAmount,
            Integer tenureMonths) {
        this.customer = customer;
        this.loanAmount = loanAmount;
        this.tenureMonths = tenureMonths;
        this.status = LoanStatus.PENDING;
        this.createdDate = LocalDateTime.now();
    }
    public Long getId() { return id; }
    public Customer getCustomer() {
        return customer;
    }
    public Double getLoanAmount() {
        return loanAmount;
    }
    public Integer getTenureMonths() {
        return tenureMonths;
    }
    public LoanStatus getStatus() {
        return status;
    }
    public LocalDateTime getCreatedDate() {
        return createdDate;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public void setCustomer(Customer c) {
        this.customer = c;
    }
    public void setLoanAmount(Double a) {
        this.loanAmount = a;
    }
    public void setTenureMonths(Integer t) {
        this.tenureMonths = t;
    }
    public void setStatus(LoanStatus s) {
        this.status = s;
    }
    public void setCreatedDate(
            LocalDateTime d) {
        this.createdDate = d;
    }
}