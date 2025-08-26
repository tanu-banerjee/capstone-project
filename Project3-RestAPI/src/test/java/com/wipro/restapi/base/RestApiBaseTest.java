package com.wipro.restapi.base;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;

public class RestApiBaseTest {
    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://reqres.in";
    }
}
