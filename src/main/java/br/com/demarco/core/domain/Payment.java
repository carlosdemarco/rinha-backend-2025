package br.com.demarco.core.domain;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class Payment {

    private UUID correlationId;
    private BigDecimal amount;
    private Instant requestedAt;

    public Payment(UUID correlationId, BigDecimal amount) {
        this.correlationId = correlationId;
        this.amount = amount;
        this.requestedAt = Instant.now();
        validate();
    }

    private void validate() {
        if (correlationId == null) {
            throw new IllegalArgumentException("correlationId is required");
        }

        if (amount == null) {
            throw new IllegalArgumentException("amount is required");
        }

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("amount must be greater than 0");
        }
    }

    public UUID getCorrelationId() {
        return correlationId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public Instant getRequestedAt() {
        return requestedAt;
    }

    public void setCorrelationId(UUID correlationId) {
        this.correlationId = correlationId;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}