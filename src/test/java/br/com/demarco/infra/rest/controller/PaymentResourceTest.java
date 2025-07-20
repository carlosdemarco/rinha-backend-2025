package br.com.demarco.infra.rest.controller;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;

import java.util.HashMap;
import java.util.Map;

@QuarkusTest
public class PaymentResourceTest {

    @Test
    public void testReceivePaymentEndpoint() {
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("correlationId", "4a7901b8-7d26-4d9d-aa19-4dc1c7cf60b3");
        requestBody.put("amount", 19.90);

        given()
            .contentType("application/json")
            .body(requestBody)
        .when()
            .post("/payments")
        .then()
            .statusCode(200);
    }

    @Test
    public void testReceivePaymentWithMissingFields() {
        Map<String, Object> requestBody = new HashMap<>();
        // Missing required fields

        given()
            .contentType("application/json")
            .body(requestBody)
        .when()
            .post("/payments")
        .then()
            .statusCode(400); // Bad request expected
    }
}