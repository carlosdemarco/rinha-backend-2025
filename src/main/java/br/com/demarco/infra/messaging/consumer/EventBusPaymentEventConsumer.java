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

import java.time.Instant;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

@ApplicationScoped
public class EventBusPaymentEventConsumer {

    private static final Logger LOG = Logger.getLogger(EventBusPaymentEventConsumer.class);

    private static final Executor executor = Executors.newFixedThreadPool(10);

    @Inject
    EventBus eventBus;

    @Inject
    ProcessingPaymentUseCase processingPaymentUseCase;

    void onStart(@Observes StartupEvent ev) {
        LOG.info("Registering payment event consumer");
        eventBus.consumer(EventBusAddresses.PAYMENT_PROCESSING, message -> {
            JsonObject jsonObject = (JsonObject) message.body();
            PaymentEvent event = jsonObject.mapTo(PaymentEvent.class);

            LOG.trace("Received payment event with correlationId: " + event.getCorrelationId() + " and amount: " + event.getAmount());

            Payment payment = new Payment(event.getCorrelationId(), event.getAmount(), Instant.now());
            CompletableFuture.supplyAsync(() -> {
                return processingPaymentUseCase.execute(payment);
            }, executor).whenComplete((result, error) -> {
                if (error != null) {
                    LOG.error("Error processing payment: " + payment.getCorrelationId(), error);
                } else {
                    LOG.trace("Payment processing completed with result: " + result + " for correlationId: " + payment.getCorrelationId());
                }
            });
        });
    }
}