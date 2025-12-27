package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Payment {

    @Id
    private Long paymentId;

    private double amount;

    private String paymentMode;

    // Default constructor
    public Payment() {
    }

    // Parameterized constructor
    public Payment(Long paymentId, double amount, String paymentMode) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.paymentMode = paymentMode;
    }

    // Getters and Setters
    public Long getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(Long paymentId) {
        this.paymentId = paymentId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }
}
