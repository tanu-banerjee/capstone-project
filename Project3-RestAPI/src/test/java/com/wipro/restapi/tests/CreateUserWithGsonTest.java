package com.wipro.restapi.tests;

import com.google.gson.Gson;
import com.wipro.restapi.base.RestApiBaseTest;
import com.wipro.restapi.payload.User;
import com.wipro.restapi.util.ResponseValidator;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class CreateUserWithGsonTest extends RestApiBaseTest {
    @Test
    public void testCreateUserWithGson() {
        User user = new User("Bob", "tester");
        Gson gson = new Gson();
        String payload = gson.toJson(user);
        Response response = given()
                .contentType(ContentType.JSON)
                .header("x-api-key", "reqres-free-v1")
                .body(payload)
                .when()
                .post("/api/users");
        ResponseValidator.validateStatusCode(response, 201);
        ResponseValidator.validateField(response, "name", "Bob");
        ResponseValidator.validateField(response, "job", "tester");
    }
}
