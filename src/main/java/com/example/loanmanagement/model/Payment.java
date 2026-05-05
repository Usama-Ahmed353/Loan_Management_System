package com.example.loanmanagement.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(name = "payments")
public class Payment {
    @Id
    @GeneratedValue(
            strategy = GenerationType.IDENTITY
    )
    private Long id;
    @ManyToOne
    @JoinColumn(
            name = "installment_id",
            nullable = false
    )
    private Installment installment;
    @Column(nullable = false)
    private Double amountPaid;
    @Column(name = "payment_date")
    private LocalDateTime paymentDate;
    @Column(name = "payment_method")
    private String paymentMethod;
    public Payment() {}
    public Payment(
            Installment installment,
            Double amountPaid,
            String paymentMethod) {
        this.installment = installment;
        this.amountPaid = amountPaid;
        this.paymentMethod = paymentMethod;
        this.paymentDate = LocalDateTime.now();
    }
    public Long getId() { return id; }
    public Installment getInstallment() {
        return installment;
    }
    public Double getAmountPaid() {
        return amountPaid;
    }
    public LocalDateTime getPaymentDate() {
        return paymentDate;
    }
    public String getPaymentMethod() {
        return paymentMethod;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public void setInstallment(
            Installment i) {
        this.installment = i;
    }
    public void setAmountPaid(Double a) {
        this.amountPaid = a;
    }
    public void setPaymentDate(
            LocalDateTime d) {
        this.paymentDate = d;
    }
    public void setPaymentMethod(String m) {
        this.paymentMethod = m;
    }
}