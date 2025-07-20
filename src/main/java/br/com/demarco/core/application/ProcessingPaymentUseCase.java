package br.com.demarco.core.application;

import br.com.demarco.core.domain.Payment;
import org.jboss.logging.Logger;

public class ProcessingPaymentUseCase {

    private static final Logger LOG = Logger.getLogger(ProcessingPaymentUseCase.class);

    public boolean execute(Payment payment) {
        LOG.info("Executing payment processing for correlationId: " + payment.getCorrelationId());

        // Business rules for payment processing

        // For now, just return success
        return true;
    }
}