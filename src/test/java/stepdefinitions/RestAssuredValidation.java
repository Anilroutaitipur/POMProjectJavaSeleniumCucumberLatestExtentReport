package stepdefinitions;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.hamcrest.Matchers.equalTo;
import static org.testng.Assert.assertEquals;

public class RestAssuredValidation {

    @Test
    public void bddExample()
    {
            Response response = RestAssured
                               .given()
                                   .baseUri("https://reqres.in")
                               .when()
                                    .get("/api/users?page=2")
                               .then()
                                       .extract().response();

            System.out.println(response.statusCode());
            System.out.println(response.getStatusLine());
            System.out.println(response.getBody().asString());
    }

    @Test
    public void getExample()
    {
        RestAssured.baseURI = "https://reqres.in";
        Response response = RestAssured.given()
                           .header("Content-Type","application/json")
                           .when()
                                 .get("/api/users?page=2")
                           .then()
                                 .statusCode(200)
                                 .extract().response();

        System.out.println(response.getStatusLine());
        System.out.println(response.asString());

    }

     @Test
    public void postExample()
     {
         RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
         String requestBody = """
         {
             "title" : "India",
             "name"  : "Anil",
             "body"  : "This is Post test created using RestAssured",
              "userId" : 1
         }
         """;
         Response response = RestAssured.given()
                 .contentType(ContentType.JSON)
                 .body(requestBody)
                 .when()
                 .post("/posts")
                 .then()
                 .statusCode(201).extract().response();

         assertEquals(response.getStatusCode(),201);
         System.out.println(response.getStatusLine());
         System.out.println(response.asString());
         System.out.println(response.jsonPath().getString("title"));

     }

     @Test
    public void putExample()
     {
         RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
         Response response = RestAssured.given()
                            .header("Content-Type","application/json")
                            .body("{\"name\":\"Anil\",\"job\":\"Lead QA\"}")
                            .when()
                            .put("/posts/1")
                            .then().statusCode(200).extract().response();

         System.out.println(response.getBody().asString());
     }

     @Test
    public void patchExample()
     {
         RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
         Response response = RestAssured.given()
                             .header("Content-Type","application/json")
                             .body("{\"job\":\"Manager\"}")
                             .when()
                             .patch("/posts/1")
                 .then().statusCode(200).extract().response();

         System.out.println(response.statusCode());
         System.out.println(response.getBody().asString());
     }

     @Test
    public void deleteExample()
     {
         RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
         Response response = RestAssured.given()
                            .when()
                            .delete("/posts/1")
                            .then()
                            .extract().response();

         System.out.println(response.statusCode());
         System.out.println(response.getBody().asString());
     }

     @Test
    public void queryParamExample()
     {
         RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
         Response response = RestAssured.given()
                             .queryParam("page",2)
                             .when()
                 .get("https://jsonplaceholder.typicode.com/users")
                 .then()
                 .statusCode(200).extract().response();

         System.out.println(response.getBody().asString());
         System.out.println(response.jsonPath().getString("id"));
         System.out.println(response.jsonPath().getString("name"));
     }

     @Test
    public void pathParamExample()
     {
         RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
         Response response = RestAssured.given()
                 .pathParam("userId",2)
                 .when()
                 .get("https://jsonplaceholder.typicode.com/users/{userId}")
                 .then()
                 .statusCode(200).extract().response();

         System.out.println(response.statusCode());
         System.out.println(response.getBody().asString());
     }

     @Test
    public void addHeaders()
     {
         RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
         Response response = RestAssured.given()
                 .header("Content-Type","application/json")
                 .header("Authorization","Bearer token123")
                 .when()
                 .get("https://jsonplaceholder.typicode.com")
                 .then().extract().response();

         System.out.println(response.getHeaders());

     }

      @Test
      public void logExample()
      {
          RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
          Response response = RestAssured.given()
                  .log().all()
                  .when()
                  .get("https://jsonplaceholder.typicode.com")
                  .then().extract().response();

          System.out.println(response.getBody().asString());
      }

      @Test
    public void extractExample()
      {
          RestAssured.baseURI = "https://reqres.in/api/users/2";
          Response response = (Response) RestAssured.given()
                  .get("https://reqres.in/api/users/2")
                  .then().extract().response();


          System.out.println(response.then().extract().body().asString());
          //System.out.println(response.body("data.first_name"),equalTo("Janet"));
          System.out.println(response.jsonPath().getString("id"));

      }

    @Test
    public void limitExample()
    {
        RestAssured.baseURI = "https://reqres.in/api/users/2";
        Response response = RestAssured.given()
                .queryParam("limit",5)
                .when()
                .get("https://dummy.restapiexample.com/api/v1/employees")
                .then().extract().response();

        System.out.println(response.statusCode());
        System.out.println(response.getBody().asString());
    }

    @Test
    public void paginationExample()
    {
        RestAssured.baseURI = "https://gorest.co.in/public/v2/users";
        Response response = RestAssured.given()
                .queryParam("page",2)
                .queryParam("per_page",5)
                .when()
                .get("https://gorest.co.in/public/v2/users")
                .then()
                .extract().response();

        System.out.println(response.getBody().asString());

    }
}


