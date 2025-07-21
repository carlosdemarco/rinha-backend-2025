package br.com.demarco.core.gateway;

import br.com.demarco.core.domain.Payment;

public interface PaymentProcessor {
    boolean processPayment(Payment payment, boolean fallback);
}