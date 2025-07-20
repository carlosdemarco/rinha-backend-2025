package br.com.demarco.infra.config;

import br.com.demarco.core.application.PaymentService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;

@ApplicationScoped
public class ApplicationConfig {

    @Produces
    @ApplicationScoped
    public PaymentService paymentService() {
        return new PaymentService();
    }
}