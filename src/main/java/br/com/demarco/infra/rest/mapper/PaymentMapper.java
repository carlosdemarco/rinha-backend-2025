package br.com.demarco.infra.rest.mapper;

import br.com.demarco.core.domain.Payment;
import br.com.demarco.infra.rest.request.PaymentRequest;

public class PaymentMapper {

    public static Payment toDomain(PaymentRequest request) {
        if (request == null) {
            return null;
        }

        return new Payment(
                request.getCorrelationId(),
                request.getAmount()
        );
    }

    public static PaymentRequest toRequest(Payment payment) {
        if (payment == null) {
            return null;
        }

        PaymentRequest request = new PaymentRequest();
        request.setCorrelationId(payment.getCorrelationId());
        request.setAmount(payment.getAmount());
        return request;
    }
}