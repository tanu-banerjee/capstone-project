package com.wipro.restapi.util;

import io.restassured.response.Response;
import org.testng.Assert;

public class ResponseValidator {
    public static void validateStatusCode(Response response, int expectedStatusCode) {
        Assert.assertEquals(response.getStatusCode(), expectedStatusCode, "Status code mismatch");
    }
    
    public static void validateStatusCode(Response response, int... expectedStatusCodes) {
        int actualStatusCode = response.getStatusCode();
        boolean isValidStatusCode = false;
        
        for (int expectedCode : expectedStatusCodes) {
            if (actualStatusCode == expectedCode) {
                isValidStatusCode = true;
                break;
            }
        }
        
        Assert.assertTrue(isValidStatusCode, "Status code " + actualStatusCode + " is not among expected status codes");
    }

    public static void validateField(Response response, String field, String expectedValue) {
        Assert.assertEquals(response.jsonPath().getString(field), expectedValue, "Field value mismatch for: " + field);
    }
}
