package br.com.demarco.infra.http;

import br.com.demarco.core.domain.Payment;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.jboss.logging.Logger;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

@ApplicationScoped
public class PaymentProcessorHttpClient {

    private static final Logger LOG = Logger.getLogger(PaymentProcessorHttpClient.class);
    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    @Inject
    @ConfigProperty(name = "payment.processor.default.url")
    String paymentProcessorDefaultUrl;

    @Inject
    @ConfigProperty(name = "payment.processor.fallback.url")
    String paymentProcessorFallbackUrl;

    private final HttpClient httpClient;

    public PaymentProcessorHttpClient() {
        this.httpClient = HttpClient.newBuilder()
                .build();
    }

    public boolean processPayment(Payment payment, boolean fallback) {
        LOG.info("Sending payment to external processor: " + payment.getCorrelationId());

        try {
            String urlBase = fallback ? paymentProcessorFallbackUrl : paymentProcessorDefaultUrl;

            Map<String, Object> payload = new HashMap<>();
            payload.put("correlationId", payment.getCorrelationId().toString());
            payload.put("amount", payment.getAmount());
            payload.put("requestedAt", payment.getRequestedAt().atOffset(ZoneOffset.UTC).format(DateTimeFormatter.ISO_OFFSET_DATE_TIME));
            String jsonPayload = OBJECT_MAPPER.writeValueAsString(payload);

            var request = HttpRequest.newBuilder()
                    .uri(URI.create(urlBase + "/payments"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(jsonPayload))
                    .build();

            var response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            int statusCode = response.statusCode();
            boolean isSuccess = statusCode >= 200 && statusCode < 300;

            if (isSuccess) {
                LOG.info("Payment successfully processed: " + payment.getCorrelationId());
                return true;
            }

            LOG.error("Payment processing failed with status code: " + statusCode);
            return false;
        } catch (Exception e) {
            LOG.error(e);
            throw new RuntimeException(e);
        }
    }
}