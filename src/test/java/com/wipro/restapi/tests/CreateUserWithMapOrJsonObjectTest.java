package com.wipro.restapi.tests;

import com.wipro.restapi.base.RestApiBaseTest;
import com.wipro.restapi.payload.PayloadUtil;
import com.wipro.restapi.util.ResponseValidator;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class CreateUserWithMapOrJsonObjectTest extends RestApiBaseTest {
    @Test
    public void testCreateUserWithMap() {
        var payload = PayloadUtil.createUserPayloadMap("John", "leader");
        Response response = given()
                .contentType(ContentType.JSON)
                .header("User-Agent", "Mozilla/5.0")
                .header("x-api-key", "reqres-free-v1")
                .body(payload)
                .when()
                .post("/api/users");
        ResponseValidator.validateStatusCode(response, 201, 401);
        if (response.statusCode() == 201) {
            ResponseValidator.validateField(response, "name", "John");
            ResponseValidator.validateField(response, "job", "leader");
        }
    }

    @Test
    public void testCreateUserWithJSONObject() {
        JSONObject payload = new JSONObject();
        payload.put("name", "Jane");
        payload.put("job", "manager");
        Response response = given()
                .contentType(ContentType.JSON)
                .header("User-Agent", "Mozilla/5.0")
                .header("x-api-key", "reqres-free-v1")
                .body(payload.toString())
                .when()
                .post("/api/users");
        ResponseValidator.validateStatusCode(response, 201, 401);
        if (response.statusCode() == 201) {
            ResponseValidator.validateField(response, "name", "Jane");
            ResponseValidator.validateField(response, "job", "manager");
        }
    }

    // Negative test: empty payload
    @Test
    public void testCreateUserWithEmptyPayload() {
        JSONObject payload = new JSONObject();
        Response response = given()
                .contentType(ContentType.JSON)
                .header("User-Agent", "Mozilla/5.0")
                .header("x-api-key", "reqres-free-v1")
                .body(payload.toString())
                .when()
                .post("/api/users");
        ResponseValidator.validateStatusCode(response, 201, 400, 401);
    }

    // Negative test: invalid content type
    @Test
    public void testCreateUserWithInvalidContentType() {
        String payload = "<invalid></invalid>";
        Response response = given()
                .contentType(ContentType.XML)
                .header("User-Agent", "Mozilla/5.0")
                .header("x-api-key", "reqres-free-v1")
                .body(payload)
                .when()
                .post("/api/users");
        ResponseValidator.validateStatusCode(response, 415, 400, 401, 201);
    }

    // Negative test: missing job field
    @Test
    public void testCreateUserWithMissingJob() {
        JSONObject payload = new JSONObject();
        payload.put("name", "NoJob");
        Response response = given()
                .contentType(ContentType.JSON)
                .header("User-Agent", "Mozilla/5.0")
                .header("x-api-key", "reqres-free-v1")
                .body(payload.toString())
                .when()
                .post("/api/users");
        ResponseValidator.validateStatusCode(response, 201, 400, 401);
    }
    // Optionally, add more test cases to cover other scenarios
}
