package br.com.demarco.infra.config;

import br.com.demarco.core.application.ProcessingPaymentUseCase;
import br.com.demarco.core.application.SendPaymentForProcessingUseCase;
import br.com.demarco.core.gateway.PaymentEventProducer;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Inject;

@ApplicationScoped
public class ApplicationConfig {

    @Inject
    PaymentEventProducer paymentEventProducer;

    @Produces
    @ApplicationScoped
    public SendPaymentForProcessingUseCase paymentService() {
        return new SendPaymentForProcessingUseCase(paymentEventProducer);
    }

    @Produces
    @ApplicationScoped
    public ProcessingPaymentUseCase processingPaymentUseCase() {
        return new ProcessingPaymentUseCase();
    }
}