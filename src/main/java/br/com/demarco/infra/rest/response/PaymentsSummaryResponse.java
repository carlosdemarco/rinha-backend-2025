package br.com.demarco.infra.rest.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.quarkus.runtime.annotations.RegisterForReflection;

import java.math.BigDecimal;

@RegisterForReflection
public class PaymentsSummaryResponse {

    @JsonProperty("default")
    private SummaryData defaultData;

    @JsonProperty("fallback")
    private SummaryData fallbackData;

    public PaymentsSummaryResponse() {
    }

    public PaymentsSummaryResponse(SummaryData defaultData, SummaryData fallbackData) {
        this.defaultData = defaultData;
        this.fallbackData = fallbackData;
    }

    public SummaryData getDefaultData() {
        return defaultData;
    }

    public void setDefaultData(SummaryData defaultData) {
        this.defaultData = defaultData;
    }

    public SummaryData getFallbackData() {
        return fallbackData;
    }

    public void setFallbackData(SummaryData fallbackData) {
        this.fallbackData = fallbackData;
    }

    public static class SummaryData {
        @JsonProperty("totalRequests")
        private Integer totalRequests;

        @JsonProperty("totalAmount")
        private BigDecimal totalAmount;

        public SummaryData() {
        }

        public SummaryData(Integer totalRequests, BigDecimal totalAmount) {
            this.totalRequests = totalRequests;
            this.totalAmount = totalAmount;
        }

        public Integer getTotalRequests() {
            return totalRequests;
        }

        public void setTotalRequests(Integer totalRequests) {
            this.totalRequests = totalRequests;
        }

        public BigDecimal getTotalAmount() {
            return totalAmount;
        }

        public void setTotalAmount(BigDecimal totalAmount) {
            this.totalAmount = totalAmount;
        }
    }
}