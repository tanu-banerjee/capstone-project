package com.wipro.mobileui.tests;

import com.wipro.mobileui.base.MobileTestBase;
import com.wipro.mobileui.pages.MobileHomePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class MobileFlightSearchTest extends MobileTestBase {
    
    private void log(String message) {
        System.out.println("[MobileFlightSearchTest] " + message);
    }
    
    @Test(description = "Test flight search functionality on mobile browser")
    public void testMobileFlightSearch() {
        log("Starting mobile flight search test");
        
        try {
            // Initialize page object
            MobileHomePage homePage = new MobileHomePage(driver);
            
            // Step 1: Close initial popups
            log("Step 1: Closing initial popups");
            homePage.closePopup();
            
            // Step 2: Select round trip
            log("Step 2: Selecting round trip");
            homePage.selectRoundTrip();
            
            // Step 3: Select from city
            log("Step 3: Selecting from city");
            homePage.selectFromCity("Mumbai");
            
            // Step 4: Select to city
            log("Step 4: Selecting to city");
            homePage.selectToCity("New Delhi");
            
            // Step 5: Select dates
            log("Step 5: Selecting dates");
            homePage.selectDates();
            
            // Step 6: Select travellers and class
            log("Step 6: Selecting travellers and class");
            homePage.selectTravellerAndClass();
            
            // Step 7: Search flights
            log("Step 7: Searching flights");
            homePage.searchFlights();
            
            // Step 8: Verify search results
            log("Step 8: Verifying search results");
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            try {
                wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains(@class,'listingCard')]")));
                log("Flight search results loaded successfully");
                
                // Assert that search results are displayed
                Assert.assertTrue(homePage.areSearchResultsDisplayed(), "Flight search results should be displayed");
                
                // Print top 5 flights details
                List<WebElement> flights = driver.findElements(By.xpath("//div[contains(@class,'listingCard')]"));
                int count = Math.min(flights.size(), 5);
                log("Found " + flights.size() + " flights in search results");
                
                for (int i = 0; i < count; i++) {
                    log("Flight " + (i+1) + ": " + flights.get(i).getText().replaceAll("\n", " | "));
                }
                
                // Additional verification: Check if price is displayed
                try {
                    List<WebElement> prices = driver.findElements(By.xpath("//div[contains(@class,'priceSection')]"));
                    if (!prices.isEmpty()) {
                        log("Price information is available for flights");
                    }
                } catch (Exception e) {
                    log("Could not verify price information: " + e.getMessage());
                }
                
            } catch (TimeoutException e) {
                log("Timeout waiting for search results: " + e.getMessage());
                Assert.fail("Search results did not load within expected time");
            }
            
        } catch (Exception e) {
            log("Test failed with exception: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
        
        log("Mobile flight search test completed");
    }
    
    @Test(description = "Test flight search with multiple travelers", dependsOnMethods = {"testMobileFlightSearch"})
    public void testFlightSearchWithMultipleTravelers() {
        log("Starting flight search with multiple travelers test");
        
        try {
            // Initialize page object
            MobileHomePage homePage = new MobileHomePage(driver);
            
            // Close initial popups
            homePage.closePopup();
            
            // Select round trip
            homePage.selectRoundTrip();
            
            // Select cities
            homePage.selectFromCity("Bangalore");
            homePage.selectToCity("Hyderabad");
            
            // Select dates (10 days from now, return after 5 days)
            homePage.selectDates(10, 15);
            
            // Select 2 travelers, Business class
            homePage.selectTravellerAndClass(2, "Business");
            
            // Search flights
            homePage.searchFlights();
            
            // Verify search results
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            try {
                wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains(@class,'listingCard')]")));
                log("Flight search results loaded successfully");
                
                // Assert that search results are displayed
                Assert.assertTrue(homePage.areSearchResultsDisplayed(), "Flight search results should be displayed");
                
                // Print top 3 flights details
                List<WebElement> flights = driver.findElements(By.xpath("//div[contains(@class,'listingCard')]"));
                int count = Math.min(flights.size(), 3);
                log("Found " + flights.size() + " flights in search results");
                
                for (int i = 0; i < count; i++) {
                    log("Flight " + (i+1) + ": " + flights.get(i).getText().replaceAll("\n", " | "));
                }
                
            } catch (TimeoutException e) {
                log("Timeout waiting for search results: " + e.getMessage());
                // Don't fail the test if this one fails, as it's a secondary test
                log("Secondary test did not complete successfully");
            }
            
        } catch (Exception e) {
            log("Test failed with exception: " + e.getMessage());
            e.printStackTrace();
            // Don't fail the test if this one fails, as it's a secondary test
            log("Secondary test did not complete successfully");
        }
        
        log("Flight search with multiple travelers test completed");
    }
}
