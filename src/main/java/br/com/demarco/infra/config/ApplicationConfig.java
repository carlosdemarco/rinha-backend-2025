package br.com.demarco.infra.config;

import br.com.demarco.core.application.GetPaymentsSummaryUseCase;
import br.com.demarco.core.application.ProcessingPaymentUseCase;
import br.com.demarco.core.application.SendPaymentForProcessingUseCase;
import br.com.demarco.core.gateway.PaymentEventProducer;
import br.com.demarco.core.gateway.PaymentProcessor;
import br.com.demarco.core.gateway.PaymentRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Inject;

import java.net.http.HttpClient;

@ApplicationScoped
public class ApplicationConfig {

    @Inject
    PaymentEventProducer paymentEventProducer;
    @Inject
    PaymentProcessor paymentProcessor;
    @Inject
    PaymentRepository paymentRepository;

    @Produces
    @ApplicationScoped
    public SendPaymentForProcessingUseCase paymentService() {
        return new SendPaymentForProcessingUseCase(paymentEventProducer);
    }

    @Produces
    @ApplicationScoped
    public ProcessingPaymentUseCase processingPaymentUseCase() {
        return new ProcessingPaymentUseCase(paymentProcessor, paymentRepository);
    }

    @Produces
    @ApplicationScoped
    public GetPaymentsSummaryUseCase getPaymentsSummaryUseCase() {
        return new GetPaymentsSummaryUseCase(paymentRepository);
    }

    @Produces
    @ApplicationScoped
    public HttpClient getHttpClient() {
        return HttpClient.newBuilder().version(HttpClient.Version.HTTP_2).build();
    }
}