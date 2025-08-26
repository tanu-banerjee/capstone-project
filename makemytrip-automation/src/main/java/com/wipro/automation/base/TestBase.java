package com.wipro.automation.base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Properties;

public class TestBase {
    protected static WebDriver driver;
    protected static Properties properties;
    protected static ExtentReports extent;
    protected static ExtentTest test;
    
    static {
        extent = new ExtentReports();
        ExtentSparkReporter spark = new ExtentSparkReporter("test-output/extent-report.html");
        extent.attachReporter(spark);
    }
    
    public TestBase() {
        properties = new Properties();
        try {
            FileInputStream fis = new FileInputStream("src/main/resources/config/config.properties");
            properties.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    protected void initializeDriver() {
        String browserName = System.getProperty("browser", properties.getProperty("browser", "chrome"));
        
        switch (browserName.toLowerCase()) {
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                break;
            default:
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
                break;
        }
        
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(
            Integer.parseInt(properties.getProperty("implicit.wait", "10"))));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(
            Integer.parseInt(properties.getProperty("page.load.timeout", "30"))));
        
        driver.get(properties.getProperty("url"));
    }
    
    @BeforeSuite
    public void setupSuite() {
        extent.setSystemInfo("OS", System.getProperty("os.name"));
        extent.setSystemInfo("Java Version", System.getProperty("java.version"));
    }
    
    public static ExtentTest getTest() {
        return test;
    }
    
    @BeforeMethod
    public void setUp(Method method) {
        test = extent.createTest(method.getName());
        test.assignCategory(method.getDeclaringClass().getSimpleName());
    }
    
    protected void logStep(String message) {
        test.info(message);
    }
    
    protected void logError(String message) {
        test.fail(message);
    }
    
    protected void logWarning(String message) {
        test.warning(message);
    }

    protected void logInfo(String message) {
        test.info(message);
    }
    
    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            test.fail(result.getThrowable());
            if (driver != null) {
                String screenshotPath = captureScreenshot(result.getName());
                if (screenshotPath != null) {
                    test.addScreenCaptureFromPath(screenshotPath);
                }
            }
        }
        
        // Don't quit the driver after each test method
        // We'll quit it in the @AfterClass method instead
    }
    
    @AfterSuite
    public void tearDownSuite() {
        extent.flush();
    }
    
    @org.testng.annotations.AfterClass
    public void tearDownClass() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
    
    private String captureScreenshot(String testName) {
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File source = ts.getScreenshotAs(OutputType.FILE);
            String destination = "test-output/screenshots/" + testName + "_" + 
                LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")) + ".png";
            File targetFile = new File(destination);
            FileUtils.copyFile(source, targetFile);
            return destination;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
