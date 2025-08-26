package com.wipro.restapi.tests;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.wipro.restapi.base.RestApiBaseTest;
import com.wipro.restapi.payload.User;
import com.wipro.restapi.util.ResponseValidator;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class CreateUserWithJacksonTest extends RestApiBaseTest {
    @Test
    public void testCreateUserWithJackson() throws Exception {
        User user = new User("Alice", "developer");
        ObjectMapper mapper = new ObjectMapper();
        String payload = mapper.writeValueAsString(user);
        Response response = given()
                .contentType(ContentType.JSON)
                .header("x-api-key", "reqres-free-v1")
                .body(payload)
                .when()
                .post("/api/users");
        ResponseValidator.validateStatusCode(response, 201);
        ResponseValidator.validateField(response, "name", "Alice");
        ResponseValidator.validateField(response, "job", "developer");
    }
}
