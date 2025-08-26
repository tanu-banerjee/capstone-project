package com.wipro.mobileui.base;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;
import io.appium.java_client.remote.MobileCapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.FileInputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

public class MobileTestBase {
    protected AppiumDriver driver;
    protected static Properties properties;

    public MobileTestBase() {
        properties = new Properties();
        try {
            FileInputStream fis = new FileInputStream("src/main/resources/config/mobile_config.properties");
            properties.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    @BeforeMethod
    public void setUp() throws MalformedURLException {
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability(MobileCapabilityType.PLATFORM_NAME, properties.getProperty("platform.name"));
        caps.setCapability(MobileCapabilityType.BROWSER_NAME, properties.getProperty("browser.name"));
        caps.setCapability(MobileCapabilityType.DEVICE_NAME, properties.getProperty("device.name"));
        caps.setCapability(MobileCapabilityType.NEW_COMMAND_TIMEOUT, Integer.parseInt(properties.getProperty("command.timeout")));
        
        driver = new AppiumDriver(new URL(properties.getProperty("appium.url")), caps);
        
        // Set timeouts
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(
            Integer.parseInt(properties.getProperty("implicit.wait", "10"))));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(
            Integer.parseInt(properties.getProperty("page.load.timeout", "20"))));
            
        driver.get(properties.getProperty("url"));
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
