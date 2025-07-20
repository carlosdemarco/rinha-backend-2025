package br.com.demarco.infra.rest.controller;

import br.com.demarco.core.application.SendPaymentForProcessingUseCase;
import br.com.demarco.core.domain.Payment;
import br.com.demarco.infra.rest.mapper.PaymentMapper;
import br.com.demarco.infra.rest.request.PaymentRequest;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.jboss.logging.Logger;

@Path("/payments")
public class PaymentResource {

    private static final Logger LOG = Logger.getLogger(PaymentResource.class);

    @Inject
    SendPaymentForProcessingUseCase sendPaymentForProcessingUseCase;

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response receivePayment(@Valid PaymentRequest paymentRequest) {
        LOG.info("Payment request received with correlationId: " + paymentRequest.getCorrelationId() +
                " and amount: " + paymentRequest.getAmount());

        Payment payment = PaymentMapper.toDomain(paymentRequest);
        boolean success = sendPaymentForProcessingUseCase.execute(payment);

        if (success) {
            return Response.ok().build();
        }
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("Payment processing failed")
                .build();
    }
}