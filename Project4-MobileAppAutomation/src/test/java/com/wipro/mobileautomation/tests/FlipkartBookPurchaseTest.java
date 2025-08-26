package com.wipro.mobileautomation.tests;

import com.wipro.mobileautomation.base.MobileTestBase;
import com.wipro.mobileautomation.pages.FlipkartHomePage;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class FlipkartBookPurchaseTest extends MobileTestBase {

    /**
     * Test to purchase a book on Flipkart
     * 1. Sign in to Flipkart
     * 2. Navigate to Books category
     * 3. Navigate to Self-Help books
     * 4. Sort books by Price High to Low
     * 5. Select the first book
     * 6. Click Buy Now
     * 7. Verify that the Deliver Here button is displayed
     */
    @Parameters({"appType", "username", "password"})
    @Test(groups = {"FlipkartTests"})
    public void testBookPurchase(String appType, String username, String password) {
        FlipkartHomePage flipkartHomePage = new FlipkartHomePage(driver);
        
        // Sign in to Flipkart
        flipkartHomePage.signIn(username, password);
        
        // Verify login is successful
        Assert.assertTrue(flipkartHomePage.isLoginSuccessful(), "Login should be successful");
        
        // Navigate to Books category
        flipkartHomePage.navigateToBooks();
        
        // Navigate to Self-Help books
        flipkartHomePage.navigateToSelfHelpBooks();
        
        // Sort books by Price High to Low
        flipkartHomePage.sortByPriceHighToLow();
        
        // Select the first book
        flipkartHomePage.selectBook(0);
        
        // Click Buy Now
        flipkartHomePage.clickBuyNow();
        
        // Verify that the Deliver Here button is displayed
        Assert.assertTrue(flipkartHomePage.isDeliverHereButtonDisplayed(), "Deliver Here button should be displayed");
    }
    
    /**
     * Test to verify login loop with multiple attempts
     * This is a placeholder test that was previously implemented
     */
    @Parameters({"appType", "username", "password"})
    @Test(groups = {"FlipkartTests"}, enabled = false)
    public void testBookPurchaseLoop(String appType, String username, String password) {
        FlipkartHomePage flipkartHomePage = new FlipkartHomePage(driver);
        
        boolean isLoginSuccessful = false;
        int maxAttempts = 3;
        int attempts = 0;
        
        while (!isLoginSuccessful && attempts < maxAttempts) {
            attempts++;
            System.out.println("Login attempt: " + attempts);
            
            flipkartHomePage.signIn(username, password);
            isLoginSuccessful = flipkartHomePage.isLoginSuccessful();
        }
        
        Assert.assertTrue(isLoginSuccessful, "Login should be successful within " + maxAttempts + " attempts");
        
        // Note: Book purchase steps are implemented in the testBookPurchase method above
        // This method is kept for reference but disabled with enabled=false
    }
}
