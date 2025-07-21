package br.com.demarco.infra.http;

import br.com.demarco.core.domain.Payment;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.ProcessingException;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.jboss.logging.Logger;

import java.util.HashMap;
import java.util.Map;

@ApplicationScoped
public class PaymentProcessorHttpClient {

    private static final Logger LOG = Logger.getLogger(PaymentProcessorHttpClient.class);

    @Inject
    @ConfigProperty(name = "payment.processor.default.url")
    String paymentProcessorDefaultUrl;

    @Inject
    @ConfigProperty(name = "payment.processor.fallback.url")
    String paymentProcessorFallbackUrl;

    public boolean processPayment(Payment payment, boolean fallback) {
        LOG.info("Sending payment to external processor: " + payment.getCorrelationId());

        Client client = ClientBuilder.newClient();

        try {
            Map<String, Object> payload = new HashMap<>();
            payload.put("correlationId", payment.getCorrelationId().toString());
            payload.put("amount", payment.getAmount());

            Response response = client.target(fallback ? paymentProcessorFallbackUrl : paymentProcessorDefaultUrl)
                    .path("/payments")
                    .request(MediaType.APPLICATION_JSON)
                    .post(Entity.json(payload));

            int statusCode = response.getStatus();
            boolean isSuccess = statusCode >= 200 && statusCode < 300;

            if (isSuccess) {
                LOG.info("Payment successfully processed: " + payment.getCorrelationId());
            } else {
                LOG.error("Payment processing failed with status code: " + statusCode);
            }

            return isSuccess;
        } catch (ProcessingException e) {
            LOG.error("Error connecting to payment processor service", e);
            return false;
        } finally {
            client.close();
        }
    }
}