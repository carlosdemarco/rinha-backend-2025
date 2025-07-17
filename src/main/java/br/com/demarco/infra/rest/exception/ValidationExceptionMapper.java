package br.com.demarco.infra.rest.exception;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Provider
public class ValidationExceptionMapper implements ExceptionMapper<ConstraintViolationException> {

    @Override
    public Response toResponse(ConstraintViolationException exception) {
        List<String> errorMessages = exception.getConstraintViolations()
                .stream()
                .map(this::buildValidationErrorMessage)
                .collect(Collectors.toList());

        Map<String, Object> responseBody = new HashMap<>();
        responseBody.put("status", "BAD_REQUEST");
        responseBody.put("code", 400);
        responseBody.put("errors", errorMessages);

        return Response.status(Response.Status.BAD_REQUEST)
                .type(MediaType.APPLICATION_JSON)
                .entity(responseBody)
                .build();
    }

    private String buildValidationErrorMessage(ConstraintViolation<?> violation) {
        String propertyPath = violation.getPropertyPath().toString();
        // Remove method name from property path if present
        if (propertyPath.contains(".")) {
            propertyPath = propertyPath.substring(propertyPath.lastIndexOf(".") + 1);
        }
        return propertyPath + ": " + violation.getMessage();
    }
}