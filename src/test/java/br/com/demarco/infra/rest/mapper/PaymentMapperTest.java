package br.com.demarco.infra.rest.mapper;

import br.com.demarco.core.domain.Payment;
import br.com.demarco.infra.rest.request.PaymentRequest;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class PaymentMapperTest {

    @Test
    public void testToDomainWithValidRequest() {
        // Arrange
        UUID correlationId = UUID.randomUUID();
        BigDecimal amount = new BigDecimal("19.90");
        
        PaymentRequest request = new PaymentRequest();
        request.setCorrelationId(correlationId);
        request.setAmount(amount);
        
        // Act
        Payment payment = PaymentMapper.toDomain(request);
        
        // Assert
        assertNotNull(payment);
        assertEquals(correlationId, payment.getCorrelationId());
        assertEquals(amount, payment.getAmount());
    }
    
    @Test
    public void testToDomainWithNullRequest() {
        // Act
        Payment payment = PaymentMapper.toDomain(null);
        
        // Assert
        assertNull(payment);
    }
    
    @Test
    public void testToRequestWithValidPayment() {
        // Arrange
        UUID correlationId = UUID.randomUUID();
        BigDecimal amount = new BigDecimal("19.90");
        
        Payment payment = new Payment(correlationId, amount, Instant.now());
        
        // Act
        PaymentRequest request = PaymentMapper.toRequest(payment);
        
        // Assert
        assertNotNull(request);
        assertEquals(correlationId, request.getCorrelationId());
        assertEquals(amount, request.getAmount());
    }
    
    @Test
    public void testToRequestWithNullPayment() {
        // Act
        PaymentRequest request = PaymentMapper.toRequest(null);
        
        // Assert
        assertNull(request);
    }
}