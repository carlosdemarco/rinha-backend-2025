package br.com.demarco.core.application;

import br.com.demarco.core.domain.Payment;
import br.com.demarco.core.gateway.PaymentEventProducer;
import org.jboss.logging.Logger;

public class PaymentService {

    private static final Logger LOG = Logger.getLogger(PaymentService.class);

    private final PaymentEventProducer paymentEventProducer;

    public PaymentService(PaymentEventProducer paymentEventProducer) {
        this.paymentEventProducer = paymentEventProducer;
    }

    public boolean processPayment(Payment payment) {
        LOG.info("Processing payment with correlationId: " + payment.getCorrelationId() +
                " and amount: " + payment.getAmount());

        try {
            // Validate the payment (already done in the domain entity)

            // Send the payment for asynchronous processing
            paymentEventProducer.sendPaymentForProcessing(payment);

            // Return true to indicate that the payment was accepted for processing
            return true;
        } catch (Exception e) {
            LOG.error("Error processing payment", e);
            return false;
        }
    }
}