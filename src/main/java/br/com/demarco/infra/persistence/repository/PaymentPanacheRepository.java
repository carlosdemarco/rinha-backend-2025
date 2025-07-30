package br.com.demarco.infra.persistence.repository;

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
    
    public Long countPaymentsByDateRange(Optional<Instant> from, Optional<Instant> to) {
        if (from.isPresent() && to.isPresent()) {
            return count("requestedAt >= ?1 AND requestedAt <= ?2", from.get(), to.get());
        } else if (from.isPresent()) {
            return count("requestedAt >= ?1", from.get());
        } else if (to.isPresent()) {
            return count("requestedAt <= ?1", to.get());
        } else {
            return count();
        }
    }
    
    public BigDecimal sumAmountsByDateRange(Optional<Instant> from, Optional<Instant> to) {
        if (from.isPresent() && to.isPresent()) {
            BigDecimal result = getEntityManager()
                    .createQuery("SELECT COALESCE(SUM(p.amount), 0) FROM PaymentEntity p WHERE p.requestedAt >= :from AND p.requestedAt <= :to", BigDecimal.class)
                    .setParameter("from", from.get())
                    .setParameter("to", to.get())
                    .getSingleResult();
            return result != null ? result : BigDecimal.ZERO;
        } else if (from.isPresent()) {
            BigDecimal result = getEntityManager()
                    .createQuery("SELECT COALESCE(SUM(p.amount), 0) FROM PaymentEntity p WHERE p.requestedAt >= :from", BigDecimal.class)
                    .setParameter("from", from.get())
                    .getSingleResult();
            return result != null ? result : BigDecimal.ZERO;
        } else if (to.isPresent()) {
            BigDecimal result = getEntityManager()
                    .createQuery("SELECT COALESCE(SUM(p.amount), 0) FROM PaymentEntity p WHERE p.requestedAt <= :to", BigDecimal.class)
                    .setParameter("to", to.get())
                    .getSingleResult();
            return result != null ? result : BigDecimal.ZERO;
        } else {
            BigDecimal result = getEntityManager()
                    .createQuery("SELECT COALESCE(SUM(p.amount), 0) FROM PaymentEntity p", BigDecimal.class)
                    .getSingleResult();
            return result != null ? result : BigDecimal.ZERO;
        }
    }
}