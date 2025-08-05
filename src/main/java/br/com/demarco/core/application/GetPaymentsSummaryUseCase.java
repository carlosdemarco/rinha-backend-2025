package br.com.demarco.core.application;

import br.com.demarco.core.domain.PaymentSummary;
import br.com.demarco.core.domain.enumeration.GatewayTypeEnum;
import br.com.demarco.core.gateway.PaymentRepository;
import org.jboss.logging.Logger;

import java.time.Instant;
import java.util.Optional;

public class GetPaymentsSummaryUseCase {

    private static final Logger LOG = Logger.getLogger(GetPaymentsSummaryUseCase.class);

    PaymentRepository paymentRepository;

    public GetPaymentsSummaryUseCase(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public PaymentsSummaryResult execute(Optional<Instant> from, Optional<Instant> to) {
        LOG.trace("Executing GetPaymentsSummaryUseCase with date range from: " + from.orElse(null) + " to: " + to.orElse(null));

        try {
            PaymentSummary defaultSummary = paymentRepository.getPaymentsSummary(from, to, GatewayTypeEnum.DEFAULT);
            PaymentSummary fallbackSummary = paymentRepository.getPaymentsSummary(from, to, GatewayTypeEnum.FALLBACK);
            return new PaymentsSummaryResult(defaultSummary, fallbackSummary);
        } catch (Exception e) {
            LOG.error("Error getting payments summary", e);
            throw new RuntimeException("Failed to get payments summary", e);
        }
    }

    public static class PaymentsSummaryResult {
        private final PaymentSummary defaultSummary;
        private final PaymentSummary fallbackSummary;

        public PaymentsSummaryResult(PaymentSummary defaultSummary, PaymentSummary fallbackSummary) {
            this.defaultSummary = defaultSummary;
            this.fallbackSummary = fallbackSummary;
        }

        public PaymentSummary getDefaultSummary() {
            return defaultSummary;
        }

        public PaymentSummary getFallbackSummary() {
            return fallbackSummary;
        }
    }
}