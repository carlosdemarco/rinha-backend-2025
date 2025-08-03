package br.com.demarco.infra.messaging.events;

import br.com.demarco.core.domain.Payment;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.quarkus.runtime.annotations.RegisterForReflection;

import java.math.BigDecimal;
import java.util.UUID;

@RegisterForReflection
public class PaymentEvent {
    
    @JsonProperty("correlationId")
    private UUID correlationId;

    @JsonProperty("amount")
    private BigDecimal amount;

    @JsonProperty("status")
    private String status;
    
    public PaymentEvent() {
    }
    
    @JsonCreator
    public PaymentEvent(
            @JsonProperty("correlationId") UUID correlationId,
            @JsonProperty("amount") BigDecimal amount,
            @JsonProperty("status") String status) {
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
