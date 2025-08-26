# Appium L1+L2 Assignment

This project automates IMDB and Flipkart mobile app scenarios using Appium, Selenium, and TestNG.

## Prerequisites
- Java 11 or higher
- Maven
- Appium Server (v2.0 or higher)
- Android SDK
- Android Emulator or physical device
- IMDB and Flipkart apps installed on the device/emulator

## IMDB Scenarios
1. **Sign In Test**: 
   - Search for a movie
   - Click on Rate This Movie
   - Click on Sign In with Facebook
   - Verify that the Facebook unavailable page is displayed

2. **Top 10 Test**:
   - Navigate to Menu
   - Navigate to Top 10 This Week
   - Verify that 10 movies are displayed
   - Store and print the names of all 10 movies

3. **Compare Rating Test**:
   - Search for the first movie (The Godfather)
   - Get its rating
   - Go back to search
   - Search for the second movie (The Shawshank Redemption)
   - Get its rating
   - Compare the ratings and print which movie has a higher rating

## Flipkart Scenarios
1. **Book Purchase Test**:
   - Sign in to Flipkart
   - Navigate to Books category
   - Navigate to Self-Help books
   - Sort books by Price High to Low
   - Select the first book
   - Click Buy Now
   - Verify that the Deliver Here button is displayed

2. **Address Test**:
   - Sign in to Flipkart
   - Navigate to Profile
   - Navigate to Manage Addresses
   - Add a new address
   - Verify that the address is updated

3. **Clothing Test**:
   - Sign in to Flipkart
   - Navigate to Women's Clothing
   - Navigate to Ethnic Wear > Saree
   - Sort by Newest First
   - Select the first saree
   - Select a color option if available
   - Click Buy Now
   - Verify that the Deliver Here button is displayed

## Project Structure
- `src/main/java/com/wipro/mobileautomation/base`: Base test setup
- `src/main/java/com/wipro/mobileautomation/pages`: Page objects
- `src/test/java/com/wipro/mobileautomation/tests`: Test classes
- `testng.xml`: TestNG configuration

## Setup Instructions

### 1. Configure Appium Server
- Start Appium server on default port (4723)

### 2. Configure Device
- Connect a physical Android device via USB or start an Android emulator
- Enable USB debugging on the device
- Install IMDB and Flipkart apps on the device

### 3. Update App Package and Activity (if needed)
If the app package or activity names have changed, update them in `MobileTestBase.java`:

```java
// For IMDB
caps.setCapability("appPackage", "com.imdb.mobile");
caps.setCapability("appActivity", "com.imdb.mobile.activity.SplashActivity");

// For Flipkart
caps.setCapability("appPackage", "com.flipkart.android");
caps.setCapability("appActivity", "com.flipkart.android.activity.HomeFragmentHolderActivity");
```

### 4. Update Test Parameters (if needed)
Update the test parameters in `testng.xml` with valid credentials and test data.

## Running the Tests

### Using Maven
```bash
mvn clean test
```

### Using TestNG in IDE
Right-click on `testng.xml` and select "Run As" > "TestNG Suite"

## Test Reports
Test reports will be generated in the `target/surefire-reports` directory after running the tests with Maven.

## Screenshots
Screenshots of test failures will be saved in the `screenshots` directory.

## Troubleshooting

### Common Issues
1. **Connection Refused**: Make sure Appium server is running
2. **Device Not Found**: Check device connection and adb status
3. **Element Not Found**: Verify app package and activity names
4. **App Not Installed**: Install the required apps on the device

### Debugging Tips
- Check Appium server logs for errors
- Use `adb devices` to verify device connection
- Use `adb shell dumpsys window windows | grep -E 'mCurrentFocus'` to verify current app package and activity
