package br.com.demarco.infra.rest.controller;

import br.com.demarco.core.application.GetPaymentsSummaryUseCase;
import br.com.demarco.infra.rest.mapper.PaymentsSummaryMapper;
import br.com.demarco.infra.rest.response.PaymentsSummaryResponse;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.jboss.logging.Logger;

import java.time.Instant;
import java.time.format.DateTimeParseException;
import java.util.Optional;

@Path("/payments-summary")
public class PaymentSummaryResource {

    private static final Logger LOG = Logger.getLogger(PaymentSummaryResource.class);

    @Inject
    GetPaymentsSummaryUseCase getPaymentsSummaryUseCase;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getPaymentsSummary(@QueryParam("from") String fromParam,
                                       @QueryParam("to") String toParam) {
        LOG.info("Payments summary request received with from: " + fromParam + " and to: " + toParam);

        try {
            Optional<Instant> from = parseInstant(fromParam);
            Optional<Instant> to = parseInstant(toParam);

            GetPaymentsSummaryUseCase.PaymentsSummaryResult result = getPaymentsSummaryUseCase.execute(from, to);
            PaymentsSummaryResponse response = PaymentsSummaryMapper.toResponse(result);

            return Response.ok(response).build();
        } catch (DateTimeParseException e) {
            LOG.error("Invalid date format in request parameters", e);
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Invalid date format. Please use ISO format (e.g., 2020-07-10T12:34:56.000Z)")
                    .build();
        } catch (Exception e) {
            LOG.error("Error processing payments summary request", e);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Internal server error")
                    .build();
        }
    }

    private Optional<Instant> parseInstant(String dateString) {
        if (dateString == null || dateString.trim().isEmpty()) {
            return Optional.empty();
        }
        try {
            return Optional.of(Instant.parse(dateString.trim()));
        } catch (DateTimeParseException e) {
            throw new DateTimeParseException("Invalid date format: " + dateString, dateString, 0);
        }
    }
}
