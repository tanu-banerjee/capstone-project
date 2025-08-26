package com.wipro.automation.util;

import com.aventstack.extentreports.Status;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.wipro.automation.base.TestBase;

public class TestListener implements ITestListener {
    
    @Override
    public void onTestStart(ITestResult result) {
        TestBase.getTest().info("Test Started: " + result.getMethod().getMethodName());
    }
    
    @Override
    public void onTestSuccess(ITestResult result) {
        TestBase.getTest().pass("Test Passed: " + result.getMethod().getMethodName());
    }
    
    @Override
    public void onTestFailure(ITestResult result) {
        TestBase.getTest()
            .fail("Test Failed: " + result.getMethod().getMethodName())
            .fail(result.getThrowable());
    }
    
    @Override
    public void onTestSkipped(ITestResult result) {
        TestBase.getTest().skip("Test Skipped: " + result.getMethod().getMethodName());
    }
    
    @Override
    public void onStart(ITestContext context) {
        // Test suite started
    }
    
    @Override
    public void onFinish(ITestContext context) {
        // Test suite finished
    }
}
