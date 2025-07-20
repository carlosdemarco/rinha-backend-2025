package br.com.demarco.infra.rest.controller;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;
import java.util.Map;

@QuarkusTest
public class ValidationErrorTest {

    @Test
    public void testMissingAmount() {
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("correlationId", "4a7901b8-7d26-4d9d-aa19-4dc1c7cf60b3");
        // Missing amount field

        given()
            .contentType("application/json")
            .body(requestBody)
        .when()
            .post("/payments")
        .then()
            .statusCode(400)
            .body("status", equalTo("BAD_REQUEST"))
            .body("code", equalTo(400))
            .body("errors", hasItem(containsString("amount: amount is required")));
    }

    @Test
    public void testMissingCorrelationId() {
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("amount", 19.90);
        // Missing correlationId field

        given()
            .contentType("application/json")
            .body(requestBody)
        .when()
            .post("/payments")
        .then()
            .statusCode(400)
            .body("status", equalTo("BAD_REQUEST"))
            .body("code", equalTo(400))
            .body("errors", hasItem(containsString("correlationId: correlationId is required")));
    }

    @Test
    public void testInvalidAmount() {
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("correlationId", "4a7901b8-7d26-4d9d-aa19-4dc1c7cf60b3");
        requestBody.put("amount", 0);  // Invalid amount (must be > 0)

        given()
            .contentType("application/json")
            .body(requestBody)
        .when()
            .post("/payments")
        .then()
            .statusCode(400)
            .body("status", equalTo("BAD_REQUEST"))
            .body("code", equalTo(400))
            .body("errors", hasItem(containsString("amount must be greater than 0")));
    }
}