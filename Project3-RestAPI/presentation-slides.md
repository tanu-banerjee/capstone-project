# RestAPI Automation Project

## Presentation Slides

---

## Slide 1: Introduction

### RestAPI Automation Framework

- A comprehensive framework for testing REST APIs
- Built with RestAssured, TestNG, and Java
- Demonstrates testing of ReqRes.in API

---

## Slide 2: Technology Stack

- **Java**: Programming language
- **RestAssured**: API testing library
- **TestNG**: Test execution and reporting
- **Maven**: Dependency management and build
- **Jackson/Gson**: JSON serialization/deserialization

---

## Slide 3: Project Structure

```
src/test/java/com/wipro/restapi/
├── base/         # Base test setup
├── payload/      # Payload models and utilities
├── tests/        # Test classes
└── util/         # Validation utilities
```

---

## Slide 4: Key Features

- Multiple payload creation strategies
- Robust response validation
- Positive and negative test cases
- Authentication handling
- Comprehensive test reporting

---

## Slide 5: Test Classes

- **UserApiTest**: Core API operations (GET, POST, DELETE)
- **CreateUserWithMapOrJsonObjectTest**: Different payload formats
- **CreateUserWithJacksonTest**: POJO serialization with Jackson
- **CreateUserWithGsonTest**: POJO serialization with Gson
- **DeleteUserTest**: User deletion operations

---

## Slide 6: Demo

### Live Execution

```bash
mvn clean test
```

---

## Slide 7: Test Results

- Show TestNG HTML report
- Highlight passed tests
- Explain test execution statistics

---

## Slide 8: Challenges & Solutions

| Challenge | Solution |
|-----------|----------|
| API authentication | Implemented x-api-key header |
| Multiple valid status codes | Flexible validation logic |
| Different payload formats | Multiple creation strategies |

---

## Slide 9: Future Enhancements

- CI/CD integration
- Data-driven testing
- Enhanced reporting
- Performance testing
- API documentation integration

---

## Slide 10: Q&A

### Thank You!

---