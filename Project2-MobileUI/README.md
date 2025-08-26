# MakeMyTrip Mobile UI Automation

This project contains automated tests for the MakeMyTrip mobile web application using Appium and Selenium WebDriver.

## Project Structure

```
Project2-MobileUI/
├── makemytrip-mobile-automation/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/wipro/mobileui/
│   │   │   │   ├── base/
│   │   │   │   │   └── MobileTestBase.java
│   │   │   │   └── pages/
│   │   │   │       └── MobileHomePage.java
│   │   │   └── resources/config/
│   │   │       └── mobile_config.properties
│   │   └── test/java/com/wipro/mobileui/
│   │       └── tests/
│   │           └── MobileFlightSearchTest.java
│   └── pom.xml
└── testng.xml
```

## Prerequisites

- Java 11 or higher
- Maven 3.6 or higher
- Appium Server 2.0 or higher
- Android SDK (for Android testing)
- Android Emulator or real device
- Chrome browser installed on the device

## Configuration

The test configuration is stored in `src/main/resources/config/mobile_config.properties`:

```properties
# Mobile Platform Configuration
platform.name=Android
browser.name=Chrome
device.name=Android Emulator
appium.url=http://127.0.0.1:4723
app.url=https://www.makemytrip.com/

# Timeouts
implicit.wait=10
page.load.timeout=20
explicit.wait=8
command.timeout=60
```

## Setup Instructions

1. Start the Appium server:
   ```
   appium
   ```

2. Start an Android emulator or connect a real device

3. Make sure Chrome browser is installed on the device

## Running Tests

To run the tests, execute the following command from the project root directory:

```
mvn clean test
```

Or to run with the specific TestNG XML file:

```
mvn clean test -DsuiteXmlFile=testng.xml
```

## Test Cases

1. **testMobileFlightSearch** - Tests the basic flight search functionality:
   - Closes initial popups
   - Selects round trip
   - Selects from city (Mumbai)
   - Selects to city (New Delhi)
   - Selects dates
   - Selects traveler and class
   - Searches for flights
   - Verifies search results

2. **testFlightSearchWithMultipleTravelers** - Tests flight search with multiple travelers:
   - Selects round trip
   - Selects from city (Bangalore)
   - Selects to city (Hyderabad)
   - Selects custom dates
   - Selects 2 travelers with Business class
   - Searches for flights
   - Verifies search results

## Page Object Model

The project follows the Page Object Model design pattern:

- **MobileTestBase** - Base class that handles driver initialization and configuration
- **MobileHomePage** - Page object for the MakeMyTrip home page with methods for interacting with the UI
- **MobileFlightSearchTest** - Test class that uses the page objects to execute test scenarios

## Logging

The tests include detailed logging to help with debugging and monitoring test execution. Each step in the test is logged with a descriptive message.