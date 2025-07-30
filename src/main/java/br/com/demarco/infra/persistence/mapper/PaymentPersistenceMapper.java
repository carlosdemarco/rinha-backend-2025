package br.com.demarco.infra.persistence.mapper;

import br.com.demarco.core.domain.Payment;
import br.com.demarco.infra.persistence.entity.PaymentEntity;

public class PaymentPersistenceMapper {

    public static PaymentEntity toEntity(Payment payment) {
        if (payment == null) {
            return null;
        }

        PaymentEntity entity = new PaymentEntity();
        entity.setCorrelationId(payment.getCorrelationId());
        entity.setAmount(payment.getAmount());
        entity.setRequestedAt(payment.getRequestedAt());
        entity.setGatewayType(payment.getGatewayType());

        return entity;
    }

    public static Payment toDomain(PaymentEntity entity) {
        if (entity == null) {
            return null;
        }

        return new Payment(
                entity.getCorrelationId(),
                entity.getAmount(),
                entity.getRequestedAt(),
                entity.getGatewayType()
        );
    }
}