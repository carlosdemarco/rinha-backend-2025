package br.com.demarco.core.gateway;

import br.com.demarco.core.domain.Payment;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PaymentRepository {
    
    Payment save(Payment payment);
    
    Optional<Payment> findByCorrelationId(UUID correlationId);
    
    List<Payment> findAll();
}