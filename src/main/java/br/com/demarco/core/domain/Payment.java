package br.com.demarco.core.domain;

import br.com.demarco.core.domain.enumeration.GatewayTypeEnum;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class Payment {

    private UUID correlationId;
    private BigDecimal amount;
    private Instant requestedAt;
    private GatewayTypeEnum gatewayTypeEnum;

    public Payment(UUID correlationId, BigDecimal amount, Instant requestedAt) {
        this.correlationId = correlationId;
        this.amount = amount;
        this.requestedAt = requestedAt != null ? requestedAt : Instant.now();
        validate();
    }

    public Payment(UUID correlationId, BigDecimal amount, Instant requestedAt, GatewayTypeEnum gatewayTypeEnum) {
        this.correlationId = correlationId;
        this.amount = amount;
        this.requestedAt = requestedAt != null ? requestedAt : Instant.now();
        this.gatewayTypeEnum = gatewayTypeEnum;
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

    public GatewayTypeEnum getGatewayType() {
        return gatewayTypeEnum;
    }

    public void setGatewayType(GatewayTypeEnum gatewayTypeEnum) {
        this.gatewayTypeEnum = gatewayTypeEnum;
    }
}