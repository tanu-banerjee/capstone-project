# RestAPI Automation Project

## Overview
This project demonstrates API testing automation using RestAssured, TestNG, and Java. It includes tests for creating users via the ReqRes.in API using different payload formats and validation techniques.

## Project Structure
- `src/test/java/com/wipro/restapi/base`: Contains base test setup
- `src/test/java/com/wipro/restapi/payload`: Contains payload utilities
- `src/test/java/com/wipro/restapi/tests`: Contains test classes
- `src/test/java/com/wipro/restapi/util`: Contains validation utilities

## Prerequisites
- Java 11 or higher
- Maven

## Running the Tests

### Using run.bat
Simply double-click the `run.bat` file in the project root directory.

### Using Maven Command
Navigate to the project directory and run:
```
mvn clean test
```

## Test Cases

1. **Create User with Map Payload**
   - Creates a user using a Map-based payload
   - Validates the response status code and fields

2. **Create User with JSONObject**
   - Creates a user using a JSONObject payload
   - Validates the response status code and fields

3. **Create User with Empty Payload**
   - Attempts to create a user with an empty payload
   - Validates the response status code

4. **Create User with Invalid Content Type**
   - Attempts to create a user with XML content type
   - Validates the response status code

5. **Create User with Missing Job Field**
   - Attempts to create a user with a missing job field
   - Validates the response status code

## API Used
This project uses the [ReqRes.in](https://reqres.in/) API for testing.