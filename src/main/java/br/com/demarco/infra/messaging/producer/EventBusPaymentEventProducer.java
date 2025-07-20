package br.com.demarco.infra.messaging.producer;

import br.com.demarco.core.domain.Payment;
import br.com.demarco.core.gateway.PaymentEventProducer;
import br.com.demarco.infra.messaging.events.PaymentEvent;
import br.com.demarco.infra.messaging.EventBusAddresses;
import io.vertx.core.eventbus.EventBus;
import io.vertx.core.json.JsonObject;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.jboss.logging.Logger;

@ApplicationScoped
public class EventBusPaymentEventProducer implements PaymentEventProducer {

    private static final Logger LOG = Logger.getLogger(EventBusPaymentEventProducer.class);

    @Inject
    EventBus eventBus;

    public void sendPaymentForProcessing(Payment payment) {
        PaymentEvent event = PaymentEvent.fromPayment(payment, "PROCESSING");
        JsonObject jsonEvent = JsonObject.mapFrom(event);
        
        LOG.info("Sending payment to event bus with correlationId: " + payment.getCorrelationId());
        eventBus.publish(EventBusAddresses.PAYMENT_PROCESSING, jsonEvent);
    }
}