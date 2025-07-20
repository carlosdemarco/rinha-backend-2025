package br.com.demarco.infra.messaging.events;

import br.com.demarco.core.domain.Payment;

import java.math.BigDecimal;
import java.util.UUID;

public class PaymentEvent {
    
    private UUID correlationId;
    private BigDecimal amount;
    private String status;
    
    public PaymentEvent() {
    }
    
    public PaymentEvent(UUID correlationId, BigDecimal amount, String status) {
        this.correlationId = correlationId;
        this.amount = amount;
        this.status = status;
    }
    
    public static PaymentEvent fromPayment(Payment payment, String status) {
        return new PaymentEvent(
            payment.getCorrelationId(),
            payment.getAmount(),
            status
        );
    }
    
    public UUID getCorrelationId() {
        return correlationId;
    }
    
    public void setCorrelationId(UUID correlationId) {
        this.correlationId = correlationId;
    }
    
    public BigDecimal getAmount() {
        return amount;
    }
    
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
}