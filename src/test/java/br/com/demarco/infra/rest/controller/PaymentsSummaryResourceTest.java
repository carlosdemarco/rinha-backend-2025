package br.com.demarco.infra.rest.controller;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@QuarkusTest
public class PaymentsSummaryResourceTest {

    @Test
    public void testGetPaymentsSummaryWithoutParameters() {
        given()
                .when()
                .get("/payments-summary")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("default.totalRequests", notNullValue())
                .body("default.totalAmount", notNullValue())
                .body("fallback.totalRequests", notNullValue())
                .body("fallback.totalAmount", notNullValue());
    }

    @Test
    public void testGetPaymentsSummaryWithDateRange() {
        given()
                .queryParam("from", "2020-07-10T12:34:56.000Z")
                .queryParam("to", "2020-07-10T12:35:56.000Z")
                .when()
                .get("/payments-summary")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("default.totalRequests", notNullValue())
                .body("default.totalAmount", notNullValue())
                .body("fallback.totalRequests", notNullValue())
                .body("fallback.totalAmount", notNullValue());
    }

    @Test
    public void testGetPaymentsSummaryWithInvalidDateFormat() {
        given()
                .queryParam("from", "invalid-date")
                .when()
                .get("/payments-summary")
                .then()
                .statusCode(400);
    }

    @Test
    public void testGetPaymentsSummaryWithOnlyFromParameter() {
        given()
                .queryParam("from", "2020-07-10T12:34:56.000Z")
                .when()
                .get("/payments-summary")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON);
    }

    @Test
    public void testGetPaymentsSummaryWithOnlyToParameter() {
        given()
                .queryParam("to", "2020-07-10T12:35:56.000Z")
                .when()
                .get("/payments-summary")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON);
    }
}