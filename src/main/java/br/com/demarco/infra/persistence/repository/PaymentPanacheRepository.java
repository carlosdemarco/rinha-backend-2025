package br.com.demarco.infra.persistence.repository;

import br.com.demarco.core.domain.enumeration.GatewayTypeEnum;
import br.com.demarco.infra.persistence.entity.PaymentEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class PaymentPanacheRepository implements PanacheRepository<PaymentEntity> {
    
    public Optional<PaymentEntity> findByCorrelationId(UUID correlationId) {
        return find("correlationId", correlationId).firstResultOptional();
    }
    
    public Long countPaymentsByDateRange(Optional<Instant> from, Optional<Instant> to, GatewayTypeEnum gatewayType) {
        StringBuilder query = new StringBuilder("gatewayTypeEnum = ?1");
        int paramIndex = 2;
        
        if (from.isPresent()) {
            query.append(" AND requestedAt >= ?").append(paramIndex++);
        }
        if (to.isPresent()) {
            query.append(" AND requestedAt <= ?").append(paramIndex);
        }
        
        if (from.isPresent() && to.isPresent()) {
            return count(query.toString(), gatewayType, from.get(), to.get());
        } else if (from.isPresent()) {
            return count(query.toString(), gatewayType, from.get());
        } else if (to.isPresent()) {
            return count(query.toString(), gatewayType, to.get());
        } else {
            return count("gatewayTypeEnum = ?1", gatewayType);
        }
    }
    
    public BigDecimal sumAmountsByDateRange(Optional<Instant> from, Optional<Instant> to, GatewayTypeEnum gatewayType) {
        StringBuilder baseQuery = new StringBuilder("SELECT COALESCE(SUM(p.amount), 0) FROM PaymentEntity p WHERE p.gatewayTypeEnum = :gatewayType");
        
        if (from.isPresent()) {
            baseQuery.append(" AND p.requestedAt >= :from");
        }
        if (to.isPresent()) {
            baseQuery.append(" AND p.requestedAt <= :to");
        }
        
        var query = getEntityManager()
                .createQuery(baseQuery.toString(), BigDecimal.class)
                .setParameter("gatewayType", gatewayType);
        
        if (from.isPresent()) {
            query.setParameter("from", from.get());
        }
        if (to.isPresent()) {
            query.setParameter("to", to.get());
        }
        
        BigDecimal result = query.getSingleResult();
        return result != null ? result : BigDecimal.ZERO;
    }
}