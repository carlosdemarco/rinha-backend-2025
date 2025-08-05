package br.com.demarco.infra.http;

import br.com.demarco.core.domain.Payment;
import br.com.demarco.core.gateway.PaymentProcessor;
import org.jboss.logging.Logger;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class PaymentProcessorGateway implements PaymentProcessor {

    private static final Logger LOG = Logger.getLogger(PaymentProcessorGateway.class);

    private final PaymentProcessorHttpClient httpClient;

    @Inject
    public PaymentProcessorGateway(PaymentProcessorHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    @Override
    public boolean processPayment(Payment payment, boolean fallback) {
        LOG.trace("Processing payment through HTTP gateway: " + payment.getCorrelationId() + ", fallback: " + fallback);
        return httpClient.processPayment(payment, fallback);
    }
}