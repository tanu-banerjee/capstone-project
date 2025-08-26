package com.wipro.restapi.tests;

import com.wipro.restapi.base.RestApiBaseTest;
import com.wipro.restapi.util.ResponseValidator;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class UserApiTest extends RestApiBaseTest {

    @Test
    public void testGetListUsers() {
        Response response = given()
                .header("x-api-key", "reqres-free-v1")
                .queryParam("page", 2)
                .when()
                .get("/api/users");

        ResponseValidator.validateStatusCode(response, 200);
        Assert.assertNotNull(response.jsonPath().getList("data"), "Data list should not be null");
        Assert.assertEquals(response.jsonPath().getInt("page"), 2, "Page number should be 2");
    }

    @Test
    public void testGetSingleUser() {
        int userId = 2;
        Response response = given()
                .header("x-api-key", "reqres-free-v1")
                .pathParam("id", userId)
                .when()
                .get("/api/users/{id}");

        ResponseValidator.validateStatusCode(response, 200);
        Assert.assertEquals(response.jsonPath().getInt("data.id"), userId, "User ID should match");
        Assert.assertNotNull(response.jsonPath().getString("data.email"), "Email should not be null");
    }

    @Test
    public void testGetSingleUserNotFound() {
        Response response = given()
                .header("x-api-key", "reqres-free-v1")
                .pathParam("id", 23) // Non-existent user
                .when()
                .get("/api/users/{id}");

        ResponseValidator.validateStatusCode(response, 404);
    }

    @Test
    public void testCreateUser() {
        JSONObject payload = new JSONObject();
        payload.put("name", "morpheus");
        payload.put("job", "leader");

        Response response = given()
                .header("x-api-key", "reqres-free-v1")
                .contentType(ContentType.JSON)
                .body(payload.toString())
                .when()
                .post("/api/users");

        ResponseValidator.validateStatusCode(response, 201);
        Assert.assertEquals(response.jsonPath().getString("name"), "morpheus", "Name should match what we sent");
        Assert.assertEquals(response.jsonPath().getString("job"), "leader", "Job should match what we sent");
        Assert.assertNotNull(response.jsonPath().getString("id"), "ID should not be null");
        Assert.assertNotNull(response.jsonPath().getString("createdAt"), "Created timestamp should not be null");
    }

    @Test
    public void testDeleteUser() {
        Response response = given()
                .header("x-api-key", "reqres-free-v1")
                .pathParam("id", 2)
                .when()
                .delete("/api/users/{id}");

        ResponseValidator.validateStatusCode(response, 204);
        Assert.assertEquals(response.getBody().asString(), "", "Response body should be empty");
    }

    @Test
    public void testRegisterSuccessful() {
        JSONObject payload = new JSONObject();
        payload.put("email", "eve.holt@reqres.in");
        payload.put("password", "pistol");

        Response response = given()
                .header("x-api-key", "reqres-free-v1")
                .contentType(ContentType.JSON)
                .body(payload.toString())
                .when()
                .post("/api/register");

        ResponseValidator.validateStatusCode(response, 200);
        Assert.assertNotNull(response.jsonPath().getInt("id"), "ID should not be null");
        Assert.assertNotNull(response.jsonPath().getString("token"), "Token should not be null");
    }

    @Test
    public void testLoginSuccessful() {
        JSONObject payload = new JSONObject();
        payload.put("email", "eve.holt@reqres.in");
        payload.put("password", "cityslicka");

        Response response = given()
                .header("x-api-key", "reqres-free-v1")
                .contentType(ContentType.JSON)
                .body(payload.toString())
                .when()
                .post("/api/login");

        ResponseValidator.validateStatusCode(response, 200);
        Assert.assertNotNull(response.jsonPath().getString("token"), "Token should not be null");
    }
}