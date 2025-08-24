package stepdefinitions;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.RestAPIUtil;

import java.util.HashMap;
import java.util.Map;

public class APISteps {

    @Test
    public void verifySauceDemoGETAPI() {
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");

        Response response = RestAPIUtil.get("/service-status", headers);

        // Example assertion
        Assert.assertEquals(200, response.getStatusCode());
        System.out.println("API Response: " + response.getBody().asString());
    }

    @Test
    public void verifySauceDemoPOSTAPI() {
        // Headers
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");

        // Request Body (example: login payload)
        String requestBody = "{\n" +
                "  \"username\": \"standard_user\",\n" +
                "  \"password\": \"secret_sauce\"\n" +
                "}";

        // Calling POST method from RestAPIUtil
        Response response = RestAPIUtil.post("/login", headers, requestBody);

        // Assertions
        Assert.assertEquals(201, response.getStatusCode());
        System.out.println("POST API Response: " + response.getBody().asString());
    }

    @Test
    public void verifySauceDemoPUTAPI() {
        // Headers
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");

        // Request Body (example: update user details)
        String requestBody = "{\n" +
                "  \"username\": \"standard_user\",\n" +
                "  \"email\": \"updated_user@saucedemo.com\"\n" +
                "}";

        // Calling PUT method from RestAPIUtil
        Response response = RestAPIUtil.put("/update-user", headers, requestBody);

        // Assertions
        Assert.assertEquals(200, response.getStatusCode());
        System.out.println("PUT API Response: " + response.getBody().asString());
    }

    @Test
    public void verifySauceDemoPATCHAPI() {
        // Headers
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");

        // Body for patch (partial update)
        String body = "{ \"lastName\": \"UpdatedName\" }";

        // Example: Patch user with ID = 101
        Response response = RestAPIUtil.patch("/update-user/101", headers, body);

        // Assertions
        Assert.assertEquals(200, response.getStatusCode());
        System.out.println("PATCH API Response: " + response.getBody().asString());
    }

    @Test
    public void verifySauceDemoDELETEAPI() {
        // Headers
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");

        // Example: delete user with ID = 101
        Response response = RestAPIUtil.delete("/delete-user/101", headers);

        // Assertions
        Assert.assertEquals(200, response.getStatusCode());
        System.out.println("DELETE API Response: " + response.getBody().asString());
    }

}
