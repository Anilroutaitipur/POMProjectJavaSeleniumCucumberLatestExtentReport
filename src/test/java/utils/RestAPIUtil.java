package utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.http.ContentType;
import java.util.Map;

public class RestAPIUtil {

    // Base URL (for SauceDemo or any application you test)
    private static final String BASE_URL = "https://www.saucedemo.com";

    /**
     * GET request
     */
    public static Response get(String endpoint, Map<String, String> headers) {
        return RestAssured.given()
                .baseUri(BASE_URL)
                .headers(headers)
                .when()
                .get(endpoint)
                .then()
                .extract()
                .response();
    }

    /**
     * POST request
     */
    public static Response post(String endpoint, Map<String, String> headers, String body) {
        return RestAssured.given()
                .baseUri(BASE_URL)
                .headers(headers)
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post(endpoint)
                .then()
                .extract()
                .response();
    }

    /**
     * PUT request
     */
    public static Response put(String endpoint, Map<String, String> headers, String body) {
        return RestAssured.given()
                .baseUri(BASE_URL)
                .headers(headers)
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .put(endpoint)
                .then()
                .extract()
                .response();
    }

    // PATCH Method
    public static Response patch(String endpoint, Map<String, String> headers, String body) {
        return RestAssured
                .given()
                .headers(headers)
                .body(body)
                .when()
                .patch(BASE_URL + endpoint)
                .then()
                .extract()
                .response();
    }

    /**
     * DELETE request
     */
    public static Response delete(String endpoint, Map<String, String> headers) {
        return RestAssured.given()
                .baseUri(BASE_URL)
                .headers(headers)
                .when()
                .delete(endpoint)
                .then()
                .extract()
                .response();
    }
}

