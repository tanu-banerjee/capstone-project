package com.wipro.mobileautomation.base;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;
import io.appium.java_client.android.AndroidDriver;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import java.io.File;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

public class MobileTestBase {
    protected AppiumDriver driver;
    protected static final int IMPLICIT_WAIT = 15;
    protected static final int PAGE_LOAD_TIMEOUT = 30;
    protected static final int EXPLICIT_WAIT = 10;
    
    @BeforeClass
    @Parameters({"appType"})
    public void setUp(String appType) throws Exception {
        DesiredCapabilities caps = new DesiredCapabilities();

        // Read configurable properties (allow overrides via -Dproperty=value)
        String appiumUrl = System.getProperty("appium.url", "http://127.0.0.1:4723/wd/hub");
        String platformName = System.getProperty("platformName", "Android");
        String deviceName = System.getProperty("deviceName", "Android Emulator");
        String automationName = System.getProperty("automationName", "UiAutomator2");

        caps.setCapability("platformName", platformName);
        caps.setCapability("deviceName", deviceName);
        caps.setCapability("automationName", automationName);

        // Allow overriding app package/activity through system properties as well as use appType
        String overridePackage = System.getProperty("app.package");
        String overrideActivity = System.getProperty("app.activity");

        if (overridePackage != null && overrideActivity != null) {
            caps.setCapability("appPackage", overridePackage);
            caps.setCapability("appActivity", overrideActivity);
        } else {
            // Configure app based on test type
            if ("imdb".equalsIgnoreCase(appType)) {
                caps.setCapability("appPackage", System.getProperty("imdb.app.package", "com.imdb.mobile"));
                caps.setCapability("appActivity", System.getProperty("imdb.app.activity", "com.imdb.mobile.activity.SplashActivity"));
            } else if ("flipkart".equalsIgnoreCase(appType)) {
                caps.setCapability("appPackage", System.getProperty("flipkart.app.package", "com.flipkart.android"));
                caps.setCapability("appActivity", System.getProperty("flipkart.app.activity", "com.flipkart.android.activity.HomeFragmentHolderActivity"));
            } else {
                throw new IllegalArgumentException("Invalid app type: " + appType + ". Must be 'imdb' or 'flipkart'");
            }
        }

        try {
            driver = new AndroidDriver(new URL(appiumUrl), caps);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(IMPLICIT_WAIT));
        } catch (Exception e) {
            String message = "Failed to create Appium session. Ensure Appium server is running at " + appiumUrl
                    + " and an Android device/emulator is connected (check 'adb devices').\nOriginal error: " + e.getMessage();
            throw new RuntimeException(message, e);
        }
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
    
    /**
     * Helper method to take a screenshot on test failure
     * @param testName Name of the test for screenshot file name
     */
    protected void takeScreenshot(String testName) {
        try {
            File scrFile = driver.getScreenshotAs(OutputType.FILE);
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String fileName = testName + "_" + timestamp + ".png";
            String filePath = System.getProperty("user.dir") + "/screenshots/" + fileName;
            
            // Create screenshots directory if it doesn't exist
            File directory = new File(System.getProperty("user.dir") + "/screenshots");
            if (!directory.exists()) {
                directory.mkdirs();
            }
            
            // Copy screenshot to file
            FileUtils.copyFile(scrFile, new File(filePath));
            System.out.println("Screenshot saved to: " + filePath);
        } catch (Exception e) {
            System.err.println("Failed to take screenshot: " + e.getMessage());
        }
    }
    
    /**
     * Helper method to wait for an element to be visible
     * @param seconds Number of seconds to wait
     */
    protected void wait(int seconds) {
        try {
            Thread.sleep(seconds * 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
