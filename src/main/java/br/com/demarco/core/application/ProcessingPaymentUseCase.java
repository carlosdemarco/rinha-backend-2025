package br.com.demarco.core.application;

import br.com.demarco.core.domain.enumeration.GatewayTypeEnum;
import br.com.demarco.core.domain.Payment;
import br.com.demarco.core.gateway.PaymentProcessor;
import br.com.demarco.core.gateway.PaymentRepository;
import org.jboss.logging.Logger;

public class ProcessingPaymentUseCase {

    private static final Logger LOG = Logger.getLogger(ProcessingPaymentUseCase.class);

    private final PaymentProcessor paymentProcessor;
    private final PaymentRepository paymentRepository;

    public ProcessingPaymentUseCase(PaymentProcessor paymentProcessor, PaymentRepository paymentRepository) {
        this.paymentProcessor = paymentProcessor;
        this.paymentRepository = paymentRepository;
    }

    public boolean execute(Payment payment) {
        LOG.trace("Executing payment processing for correlationId: " + payment.getCorrelationId());

        boolean primaryResult = paymentProcessor.processPayment(payment, false);
        if (primaryResult) {
            payment.setGatewayType(GatewayTypeEnum.DEFAULT);
            paymentRepository.save(payment);
            LOG.trace("Payment processed successfully using primary processor for correlationId: " + payment.getCorrelationId());
            return true;
        }

        LOG.info("Primary payment processing failed for correlationId: " + payment.getCorrelationId() + ". Attempting fallback...");
        boolean fallbackResult = paymentProcessor.processPayment(payment, true);
        if (fallbackResult) {
            payment.setGatewayType(GatewayTypeEnum.FALLBACK);
            paymentRepository.save(payment);
            LOG.trace("Payment processed successfully using fallback processor for correlationId: " + payment.getCorrelationId());
            return true;
        } else {
            LOG.error("Both primary and fallback payment processing failed for correlationId: " + payment.getCorrelationId());
            return false;
        }
    }
}