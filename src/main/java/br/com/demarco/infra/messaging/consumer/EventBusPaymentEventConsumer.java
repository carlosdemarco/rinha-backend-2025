package br.com.demarco.infra.messaging.consumer;

import br.com.demarco.infra.messaging.events.PaymentEvent;
import br.com.demarco.infra.messaging.EventBusAddresses;
import io.quarkus.runtime.StartupEvent;
import io.vertx.core.eventbus.EventBus;
import io.vertx.core.json.JsonObject;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import org.jboss.logging.Logger;

@ApplicationScoped
public class EventBusPaymentEventConsumer {

    private static final Logger LOG = Logger.getLogger(EventBusPaymentEventConsumer.class);

    @Inject
    EventBus eventBus;

    void onStart(@Observes StartupEvent ev) {
        LOG.info("Registering payment event consumer");
        eventBus.consumer(EventBusAddresses.PAYMENT_PROCESSING, message -> {
            JsonObject jsonObject = (JsonObject) message.body();
            PaymentEvent event = jsonObject.mapTo(PaymentEvent.class);

            LOG.info("Processing payment asynchronously with correlationId: " + event.getCorrelationId() +
                    " and amount: " + event.getAmount());

            // Here you would implement the actual payment processing logic
            // For example:
            // 1. Connect to a payment gateway
            // 2. Record the transaction in a database
            // 3. Send notifications

            // Simulate processing time
            try {
                Thread.sleep(1000);
                LOG.info("Payment processed successfully: " + event.getCorrelationId());
            } catch (InterruptedException e) {
                LOG.error("Payment processing interrupted", e);
            }
        });
    }
}