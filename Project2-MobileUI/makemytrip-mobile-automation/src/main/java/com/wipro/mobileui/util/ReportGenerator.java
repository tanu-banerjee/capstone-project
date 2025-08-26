package com.wipro.mobileui.util;

import org.testng.ITestResult;
import org.testng.ITestContext;
import org.testng.ITestListener;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Custom TestNG listener to generate HTML reports for test execution
 */
public class ReportGenerator implements ITestListener {
    
    private int totalTests = 0;
    private int passedTests = 0;
    private int failedTests = 0;
    private int skippedTests = 0;
    private List<TestResult> testResults = new ArrayList<>();
    
    private static class TestResult {
        String name;
        String status;
        long duration;
        String startTime;
        String description;
        String errorMessage;
        
        public TestResult(String name, String status, long duration, String startTime, String description, String errorMessage) {
            this.name = name;
            this.status = status;
            this.duration = duration;
            this.startTime = startTime;
            this.description = description;
            this.errorMessage = errorMessage;
        }
    }
    
    public void onStart(ITestContext context) {
        // Create reports directory if it doesn't exist
        File reportsDir = new File("target/mobile-reports");
        if (!reportsDir.exists()) {
            reportsDir.mkdirs();
        }
    }
    
    public void onFinish(ITestContext context) {
        generateReport();
    }
    
    public void onTestStart(ITestResult result) {
        totalTests++;
    }
    
    public void onTestSuccess(ITestResult result) {
        passedTests++;
        recordTestResult(result, "PASSED", null);
    }
    
    public void onTestFailure(ITestResult result) {
        failedTests++;
        recordTestResult(result, "FAILED", result.getThrowable() != null ? result.getThrowable().getMessage() : "Unknown error");
    }
    
    public void onTestSkipped(ITestResult result) {
        skippedTests++;
        recordTestResult(result, "SKIPPED", result.getThrowable() != null ? result.getThrowable().getMessage() : "Test skipped");
    }
    
    // Additional methods required by ITestListener interface
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        // Not implemented
    }
    
    public void onTestFailedWithTimeout(ITestResult result) {
        onTestFailure(result);
    }
    
    private void recordTestResult(ITestResult result, String status, String errorMessage) {
        String testName = result.getMethod().getMethodName();
        long duration = result.getEndMillis() - result.getStartMillis();
        String startTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(result.getStartMillis()));
        String description = result.getMethod().getDescription() != null ? result.getMethod().getDescription() : "";
        
        testResults.add(new TestResult(testName, status, duration, startTime, description, errorMessage));
    }
    
    private void generateReport() {
        try {
            // Read the template file
            String templatePath = "src/main/resources/report-template.html";
            String template = new String(Files.readAllBytes(Paths.get(templatePath)));
            
            // Replace summary counts
            template = template.replace("<p id=\"total-tests\">2</p>", "<p id=\"total-tests\">" + totalTests + "</p>");
            template = template.replace("<p id=\"passed-tests\">2</p>", "<p id=\"passed-tests\">" + passedTests + "</p>");
            template = template.replace("<p id=\"failed-tests\">0</p>", "<p id=\"failed-tests\">" + failedTests + "</p>");
            template = template.replace("<p id=\"skipped-tests\">0</p>", "<p id=\"skipped-tests\">" + skippedTests + "</p>");
            
            // Generate table rows for test results
            StringBuilder tableRows = new StringBuilder();
            for (TestResult result : testResults) {
                tableRows.append("<tr>\n");
                tableRows.append("    <td>").append(result.name).append("</td>\n");
                tableRows.append("    <td class=\"status-").append(result.status.toLowerCase()).append("\">").append(result.status).append("</td>\n");
                tableRows.append("    <td>").append(result.duration).append("</td>\n");
                tableRows.append("    <td>").append(result.startTime).append("</td>\n");
                tableRows.append("</tr>\n");
            }
            
            // Replace the example table rows with actual results
            template = template.replaceAll("<tr>\\s*<td>testMobileFlightSearch</td>[\\s\\S]*?</tr>\\s*<tr>\\s*<td>testFlightSearchWithMultipleTravelers</td>[\\s\\S]*?</tr>", tableRows.toString());
            
            // Generate test method details
            StringBuilder methodDetails = new StringBuilder();
            for (TestResult result : testResults) {
                methodDetails.append("<div class=\"test-method\">\n");
                methodDetails.append("    <h3>Test Method: ").append(result.name).append("</h3>\n");
                methodDetails.append("    <p class=\"duration\">Duration: ").append(result.duration / 1000.0).append(" seconds</p>\n");
                if (!result.description.isEmpty()) {
                    methodDetails.append("    <p>Description: ").append(result.description).append("</p>\n");
                }
                
                if ("FAILED".equals(result.status) && result.errorMessage != null) {
                    methodDetails.append("    <div class=\"error-details\">\n");
                    methodDetails.append("        <h4>Error:</h4>\n");
                    methodDetails.append("        <pre>").append(result.errorMessage).append("</pre>\n");
                    methodDetails.append("    </div>\n");
                }
                
                methodDetails.append("</div>\n\n");
            }
            
            // Replace the example method details with actual results
            template = template.replaceAll("<div class=\"test-method\">\\s*<h3>Test Method: testMobileFlightSearch</h3>[\\s\\S]*?<div class=\"test-method\">\\s*<h3>Test Method: testFlightSearchWithMultipleTravelers</h3>[\\s\\S]*?</div>\\s*</div>", methodDetails.toString());
            
            // Write the report to a file
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String reportPath = "target/mobile-reports/mobile-report-" + timestamp + ".html";
            Files.write(Paths.get(reportPath), template.getBytes());
            
            System.out.println("\n\nMobile UI Test Report generated at: " + new File(reportPath).getAbsolutePath());
            
        } catch (IOException e) {
            System.err.println("Failed to generate report: " + e.getMessage());
            e.printStackTrace();
        }
    }
}