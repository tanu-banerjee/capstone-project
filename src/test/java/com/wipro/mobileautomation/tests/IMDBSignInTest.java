package com.wipro.mobileautomation.tests;

import com.wipro.mobileautomation.base.MobileTestBase;
import com.wipro.mobileautomation.pages.IMDBHomePage;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class IMDBSignInTest extends MobileTestBase {
    /**
     * Test to verify that Facebook sign-in is unavailable
     * 1. Search for a movie
     * 2. Click on Rate This Movie
     * 3. Click on Sign In with Facebook
     * 4. Verify that the Facebook unavailable page is displayed
     */
    @Parameters({"appType"})
    @Test(groups = {"IMDBTests"})
    public void testSignInWithFacebookUnavailable(String appType) {
        IMDBHomePage imdb = new IMDBHomePage(driver);
        imdb.searchMovie("Inception", "2010");
        imdb.clickRateThisMovie();
        imdb.clickSignInWithFacebook();
        Assert.assertTrue(imdb.isFacebookUnavailablePageDisplayed(), "Facebook unavailable page not displayed");
    }
}
