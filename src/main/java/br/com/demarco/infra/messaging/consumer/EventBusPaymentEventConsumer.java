package br.com.demarco.infra.messaging.consumer;

import br.com.demarco.core.application.ProcessingPaymentUseCase;
import br.com.demarco.core.domain.Payment;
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

    @Inject
    ProcessingPaymentUseCase processingPaymentUseCase;

    void onStart(@Observes StartupEvent ev) {
        LOG.info("Registering payment event consumer");
        eventBus.consumer(EventBusAddresses.PAYMENT_PROCESSING, message -> {
            JsonObject jsonObject = (JsonObject) message.body();
            PaymentEvent event = jsonObject.mapTo(PaymentEvent.class);

            LOG.info("Processing payment asynchronously with correlationId: " + event.getCorrelationId() +
                    " and amount: " + event.getAmount());

            try {
                Payment payment = new Payment(event.getCorrelationId(), event.getAmount());
                boolean result = processingPaymentUseCase.execute(payment);

                if (result) {
                    LOG.info("Payment processed successfully: " + event.getCorrelationId());
                } else {
                    LOG.warn("Payment processing failed: " + event.getCorrelationId());
                }
            } catch (Exception e) {
                LOG.error("Payment processing error", e);
            }
        });
    }
}