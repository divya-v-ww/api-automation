package apiautomation.apitest;

import apiautomation.apibase.Basetest;
import apiautomation.apiutils.DataproviderUtil;
import apiautomation.apiutils.Loggerapi;
import apiautomation.apiutils.PayloadUtil;

import io.restassured.response.Response;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import io.qameta.allure.testng.AllureTestNg;

@Listeners(AllureTestNg.class)
public class apitestusers extends Basetest {

    // ---------------- GET ----------------
    @Test(description = "Get user using GET /users/1")
    public void getUser() {

        String endpoint = "/users/1";
        int expectedStatus = 200;

        Response response = given().when().get(endpoint);

        Loggerapi.logResponse("GET", endpoint, response);
        Loggerapi.logResult("GET", endpoint, response, expectedStatus);

        response.then()
                .statusCode(200)
                .body("id", equalTo(1));
    }

    // ---------------- POST (DataProvider) ----------------
    @Test(
        dataProvider = "userData",
        dataProviderClass = DataproviderUtil.class,
        description = "Create user using POST /users with DataProvider"
    )
    public void postUser(String name, String job) {

        String endpoint = "/users";
        int expectedStatus = 201;

        String payload = PayloadUtil.createUserPayload(name, job);

        Response response =
                given()
                    .header("Content-Type", "application/json")
                    .body(payload)
                .when()
                    .post(endpoint);

        Loggerapi.logResponse("POST", endpoint, response);
        Loggerapi.logResult("POST", endpoint, response, expectedStatus);

        response.then()
                .statusCode(201)
                .body("name", equalTo(name))
                .body("job", equalTo(job));
    }

    // ---------------- PUT (DataProvider) ----------------
    @Test(
        dataProvider = "userData",
        dataProviderClass = DataproviderUtil.class,
        description = "Update user using PUT /users/1 with DataProvider"
    )
    public void putUser(String name, String job) {

        String endpoint = "/users/1";
        int expectedStatus = 200;

        String payload = PayloadUtil.createUserPayload(name, job);

        Response response =
                given()
                    .header("Content-Type", "application/json")
                    .body(payload)
                .when()
                    .put(endpoint);

        Loggerapi.logResponse("PUT", endpoint, response);
        Loggerapi.logResult("PUT", endpoint, response, expectedStatus);

        response.then()
                .statusCode(200)
                .body("name", equalTo(name))
                .body("job", equalTo(job));
    }

    // ---------------- DELETE ----------------
    @Test(description = "Delete user using DELETE /users/1")
    public void deleteUser() {

        String endpoint = "/users/1";
        int expectedStatus = 200;

        Response response = given().when().delete(endpoint);

        Loggerapi.logResponse("DELETE", endpoint, response);
        Loggerapi.logResult("DELETE", endpoint, response, expectedStatus);

        response.then().statusCode(200);
    }
}

 