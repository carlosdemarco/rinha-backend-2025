package br.com.demarco.infra.rest;

import br.com.demarco.infra.rest.request.PaymentRequest;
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
    
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response receivePayment(@Valid PaymentRequest paymentRequest) {
        LOG.info("Payment received with correlationId: " + paymentRequest.getCorrelationId() + 
                 " and amount: " + paymentRequest.getAmount());
        
        // Here you would add your business logic to process the payment
        
        // Return 200 OK with empty body as requested
        return Response.ok().build();
    }
}