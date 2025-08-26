package com.wipro.mobileautomation.tests;

import com.wipro.mobileautomation.base.MobileTestBase;
import com.wipro.mobileautomation.pages.FlipkartHomePage;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class FlipkartClothingTest extends MobileTestBase {

    /**
     * Test to purchase clothing on Flipkart
     * 1. Sign in to Flipkart
     * 2. Navigate to Women's Clothing
     * 3. Navigate to Ethnic Wear > Saree
     * 4. Sort by Newest First
     * 5. Select the first saree
     * 6. Select a color option if available
     * 7. Click Buy Now
     * 8. Verify that the Deliver Here button is displayed
     */
    @Parameters({"appType", "username", "password"})
    @Test(groups = {"FlipkartTests"})
    public void testClothingPurchase(String appType, String username, String password) {
        FlipkartHomePage flipkartHomePage = new FlipkartHomePage(driver);
        
        // Sign in to Flipkart
        flipkartHomePage.signIn(username, password);
        
        // Verify login is successful
        Assert.assertTrue(flipkartHomePage.isLoginSuccessful(), "Login should be successful");
        
        // Navigate to Women's Clothing
        flipkartHomePage.navigateToWomensClothing();
        
        // Navigate to Ethnic Wear > Saree
        flipkartHomePage.navigateToSarees();
        
        // Sort by Newest First
        flipkartHomePage.sortByNewestFirst();
        
        // Select the first saree
        flipkartHomePage.selectSaree(0);
        
        try {
            // Try to select a color option if available
            flipkartHomePage.selectColor(0);
        } catch (Exception e) {
            // Color selection might not be available for all sarees
            System.out.println("Color selection not available or failed: " + e.getMessage());
        }
        
        // Click Buy Now
        flipkartHomePage.clickBuyNow();
        
        // Verify that the Deliver Here button is displayed
        Assert.assertTrue(flipkartHomePage.isDeliverHereButtonDisplayed(), "Deliver Here button should be displayed");
    }
}