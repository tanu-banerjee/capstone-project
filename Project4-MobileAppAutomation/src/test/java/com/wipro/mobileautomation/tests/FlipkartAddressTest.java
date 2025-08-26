package com.wipro.mobileautomation.tests;

import com.wipro.mobileautomation.base.MobileTestBase;
import com.wipro.mobileautomation.pages.FlipkartHomePage;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class FlipkartAddressTest extends MobileTestBase {

    /**
     * Test to add a new address on Flipkart
     * 1. Sign in to Flipkart
     * 2. Navigate to Profile
     * 3. Navigate to Manage Addresses
     * 4. Add a new address
     * 5. Verify that the address is updated
     */
    @Parameters({"appType", "username", "password", "name", "phone", "pincode", "address", "city", "state"})
    @Test(groups = {"FlipkartTests"})
    public void testAddNewAddress(String appType, String username, String password, 
                                String name, String phone, String pincode, 
                                String address, String city, String state) {
        FlipkartHomePage flipkartHomePage = new FlipkartHomePage(driver);
        
        // Sign in to Flipkart
        flipkartHomePage.signIn(username, password);
        
        // Verify login is successful
        Assert.assertTrue(flipkartHomePage.isLoginSuccessful(), "Login should be successful");
        
        // Navigate to Profile
        flipkartHomePage.navigateToProfile();
        
        // Navigate to Manage Addresses
        flipkartHomePage.navigateToManageAddresses();
        
        // Add a new address
        flipkartHomePage.addNewAddress(name, phone, pincode, address, city, state);
        
        // Verify that the address is updated
        Assert.assertTrue(flipkartHomePage.isAddressUpdated(address), "Address should be updated");
    }
}