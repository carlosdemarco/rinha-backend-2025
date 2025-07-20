package br.com.demarco.core.gateway;

import br.com.demarco.core.domain.Payment;

public interface PaymentEventProducer {
    void sendPaymentForProcessing(Payment payment);
}
