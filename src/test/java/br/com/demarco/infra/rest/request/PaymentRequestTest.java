package br.com.demarco.infra.rest.request;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Set;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class PaymentRequestTest {

    private static Validator validator;

    @BeforeAll
    public static void setupValidator() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    public void testValidPaymentRequest() {
        // Arrange
        PaymentRequest request = new PaymentRequest();
        request.setCorrelationId(UUID.randomUUID());
        request.setAmount(new BigDecimal("19.90"));

        // Act
        Set<ConstraintViolation<PaymentRequest>> violations = validator.validate(request);

        // Assert
        assertTrue(violations.isEmpty(), "Valid payment request should not have validation errors");
    }

    @Test
    public void testNullCorrelationId() {
        // Arrange
        PaymentRequest request = new PaymentRequest();
        request.setCorrelationId(null);
        request.setAmount(new BigDecimal("19.90"));

        // Act
        Set<ConstraintViolation<PaymentRequest>> violations = validator.validate(request);

        // Assert
        assertEquals(1, violations.size(), "Should have one validation error");
        assertEquals("correlationId is required", violations.iterator().next().getMessage());
    }

    @Test
    public void testNullAmount() {
        // Arrange
        PaymentRequest request = new PaymentRequest();
        request.setCorrelationId(UUID.randomUUID());
        request.setAmount(null);

        // Act
        Set<ConstraintViolation<PaymentRequest>> violations = validator.validate(request);

        // Assert
        assertEquals(1, violations.size(), "Should have one validation error");
        assertEquals("amount is required", violations.iterator().next().getMessage());
    }

    @Test
    public void testZeroAmount() {
        // Arrange
        PaymentRequest request = new PaymentRequest();
        request.setCorrelationId(UUID.randomUUID());
        request.setAmount(BigDecimal.ZERO);

        // Act
        Set<ConstraintViolation<PaymentRequest>> violations = validator.validate(request);

        // Assert
        assertEquals(1, violations.size(), "Should have one validation error");
        assertEquals("amount must be greater than 0", violations.iterator().next().getMessage());
    }

    @Test
    public void testNegativeAmount() {
        // Arrange
        PaymentRequest request = new PaymentRequest();
        request.setCorrelationId(UUID.randomUUID());
        request.setAmount(new BigDecimal("-10.00"));

        // Act
        Set<ConstraintViolation<PaymentRequest>> violations = validator.validate(request);

        // Assert
        assertEquals(1, violations.size(), "Should have one validation error");
        assertEquals("amount must be greater than 0", violations.iterator().next().getMessage());
    }

    @Test
    public void testGettersAndSetters() {
        // Arrange
        UUID correlationId = UUID.randomUUID();
        BigDecimal amount = new BigDecimal("19.90");
        
        // Act
        PaymentRequest request = new PaymentRequest();
        request.setCorrelationId(correlationId);
        request.setAmount(amount);
        
        // Assert
        assertEquals(correlationId, request.getCorrelationId(), "CorrelationId getter should return the set value");
        assertEquals(amount, request.getAmount(), "Amount getter should return the set value");
    }
}