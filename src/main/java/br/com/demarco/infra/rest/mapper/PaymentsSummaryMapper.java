package br.com.demarco.infra.rest.mapper;

import br.com.demarco.core.application.GetPaymentsSummaryUseCase;
import br.com.demarco.infra.rest.response.PaymentsSummaryResponse;

public class PaymentsSummaryMapper {

    public static PaymentsSummaryResponse toResponse(GetPaymentsSummaryUseCase.PaymentsSummaryResult result) {
        PaymentsSummaryResponse.SummaryData defaultData = new PaymentsSummaryResponse.SummaryData(
                result.getDefaultSummary().getTotalRequests(),
                result.getDefaultSummary().getTotalAmount()
        );

        PaymentsSummaryResponse.SummaryData fallbackData = new PaymentsSummaryResponse.SummaryData(
                result.getFallbackSummary().getTotalRequests(),
                result.getFallbackSummary().getTotalAmount()
        );

        return new PaymentsSummaryResponse(defaultData, fallbackData);
    }
}