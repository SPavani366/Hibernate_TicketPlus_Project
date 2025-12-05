package com.jspiders.entity;

import com.jspiders.enums.PaymentMethod;
import com.jspiders.enums.PaymentStatus;

import java.time.LocalDate;

public class PaymentEntity {
    private Long id;
    private Long booking_id;
    private double amount;
    private PaymentMethod method;
    private PaymentStatus status;
    private String txn_ref;
    private LocalDate paid_at;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getBooking_id() {
        return booking_id;
    }

    public void setBooking_id(Long booking_id) {
        this.booking_id = booking_id;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public PaymentMethod getMethod() {
        return method;
    }

    public void setMethod(PaymentMethod method) {
        this.method = method;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentStatus status) {
        this.status = status;
    }

    public String getTxn_ref() {
        return txn_ref;
    }

    public void setTxn_ref(String txn_ref) {
        this.txn_ref = txn_ref;
    }

    public LocalDate getPaid_at() {
        return paid_at;
    }

    public void setPaid_at(LocalDate paid_at) {
        this.paid_at = paid_at;
    }
}
