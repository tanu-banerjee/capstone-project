package com.wipro.restapi.tests;

import com.wipro.restapi.base.RestApiBaseTest;
import com.wipro.restapi.util.ResponseValidator;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class DeleteUserTest extends RestApiBaseTest {
    @Test
    public void testDeleteUser() {
        // Create a user first
        String payload = "{\"name\":\"DeleteMe\",\"job\":\"toDelete\"}";
        Response createResponse = given()
                .contentType(ContentType.JSON)
                .header("x-api-key", "reqres-free-v1")
                .body(payload)
                .when()
                .post("/api/users");
        ResponseValidator.validateStatusCode(createResponse, 201);
        String userId = createResponse.jsonPath().getString("id");

        // Delete the user
        Response deleteResponse = given()
                .header("x-api-key", "reqres-free-v1")
                .when()
                .delete("/api/users/" + userId);
        ResponseValidator.validateStatusCode(deleteResponse, 204);
    }
}
