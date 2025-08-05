package br.com.demarco.core.application;

import br.com.demarco.core.domain.Payment;
import br.com.demarco.core.gateway.PaymentEventProducer;
import org.jboss.logging.Logger;

public class SendPaymentForProcessingUseCase {

    private static final Logger LOG = Logger.getLogger(SendPaymentForProcessingUseCase.class);

    private final PaymentEventProducer paymentEventProducer;

    public SendPaymentForProcessingUseCase(PaymentEventProducer paymentEventProducer) {
        this.paymentEventProducer = paymentEventProducer;
    }

    public boolean execute(Payment payment) {
        LOG.trace("Processing payment with correlationId: " + payment.getCorrelationId() +
                " and amount: " + payment.getAmount());

        try {
            paymentEventProducer.sendPaymentForProcessing(payment);
            return true;
        } catch (Exception e) {
            LOG.error("Error processing payment", e);
            return false;
        }
    }
}