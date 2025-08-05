package br.com.demarco.infra.persistence.repository;

import br.com.demarco.core.domain.Payment;
import br.com.demarco.core.domain.PaymentSummary;
import br.com.demarco.core.domain.enumeration.GatewayTypeEnum;
import br.com.demarco.core.gateway.PaymentRepository;
import br.com.demarco.infra.persistence.entity.PaymentEntity;
import br.com.demarco.infra.persistence.mapper.PaymentPersistenceMapper;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.jboss.logging.Logger;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@ApplicationScoped
public class PaymentRepositoryImpl implements PaymentRepository {

    private static final Logger LOG = Logger.getLogger(PaymentRepositoryImpl.class);

    @Inject
    PaymentPanacheRepository repository;

    @Override
    @Transactional
    public Payment save(Payment payment) {
        PaymentEntity entity = PaymentPersistenceMapper.toEntity(payment);

        Optional<PaymentEntity> existingEntity = repository.findByCorrelationId(payment.getCorrelationId());

        if (existingEntity.isPresent()) {
            LOG.trace("Updating existing payment with correlationId: " + payment.getCorrelationId());
            PaymentEntity existing = existingEntity.get();
            existing.setAmount(entity.getAmount());
            existing.setGatewayType(entity.getGatewayType());
            repository.persist(existing);
            return PaymentPersistenceMapper.toDomain(existing);
        } else {
            LOG.trace("Creating new payment with correlationId: " + payment.getCorrelationId());
            repository.persist(entity);
            return PaymentPersistenceMapper.toDomain(entity);
        }
    }

    @Override
    public Optional<Payment> findByCorrelationId(UUID correlationId) {
        return repository.findByCorrelationId(correlationId)
                .map(PaymentPersistenceMapper::toDomain);
    }

    @Override
    public List<Payment> findAll() {
        return repository.listAll()
                .stream()
                .map(PaymentPersistenceMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public PaymentSummary getPaymentsSummary(Optional<Instant> from, Optional<Instant> to, GatewayTypeEnum gatewayType) {
        LOG.trace("Getting payments summary with date range from: " + from.orElse(null) +
                " to: " + to.orElse(null) + " for gateway type: " + gatewayType);

        Long totalRequests = repository.countPaymentsByDateRange(from, to, gatewayType);
        BigDecimal totalAmount = repository.sumAmountsByDateRange(from, to, gatewayType);

        return new PaymentSummary(totalRequests.intValue(), totalAmount);
    }
}