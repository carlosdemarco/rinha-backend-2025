package br.com.demarco.core.domain;

import java.math.BigDecimal;

public class PaymentSummary {

    private final Integer totalRequests;
    private final BigDecimal totalAmount;

    public PaymentSummary(Integer totalRequests, BigDecimal totalAmount) {
        this.totalRequests = totalRequests != null ? totalRequests : 0;
        this.totalAmount = totalAmount != null ? totalAmount : BigDecimal.ZERO;
    }

    public Integer getTotalRequests() {
        return totalRequests;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }
}