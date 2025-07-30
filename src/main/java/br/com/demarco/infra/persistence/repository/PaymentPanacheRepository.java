package br.com.demarco.infra.persistence.repository;

import br.com.demarco.infra.persistence.entity.PaymentEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class PaymentPanacheRepository implements PanacheRepository<PaymentEntity> {
    
    public Optional<PaymentEntity> findByCorrelationId(UUID correlationId) {
        return find("correlationId", correlationId).firstResultOptional();
    }
}