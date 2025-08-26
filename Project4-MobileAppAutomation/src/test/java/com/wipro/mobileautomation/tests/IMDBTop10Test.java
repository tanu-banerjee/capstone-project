package com.wipro.mobileautomation.tests;

import com.wipro.mobileautomation.base.MobileTestBase;
import com.wipro.mobileautomation.pages.IMDBHomePage;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

public class IMDBTop10Test extends MobileTestBase {

    /**
     * Test to verify the top 10 movies of the week
     * 1. Navigate to Menu
     * 2. Navigate to Top 10 This Week
     * 3. Verify that 10 movies are displayed
     * 4. Store the names of all 10 movies
     */
    @Parameters({"appType"})
    @Test(groups = {"IMDBTests"})
    public void testTop10Movies(String appType) {
        IMDBHomePage imdbHomePage = new IMDBHomePage(driver);
        
        // Navigate to Top 10 This Week
        imdbHomePage.navigateToTop10ThisWeek();

        // Store the names of all 10 movies
        List<String> movieNames = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            String movieName = imdbHomePage.getMovieAtPosition(i);
            System.out.println("Movie #" + i + ": " + movieName);
            movieNames.add(movieName);
        }
        
        // Verify that 10 movies are displayed
        Assert.assertEquals(movieNames.size(), 10, "Expected 10 movies in the Top 10 list");
        
        // Verify that all movie names are not empty
        for (int i = 0; i < movieNames.size(); i++) {
            Assert.assertFalse(movieNames.get(i).isEmpty(), "Movie name at position " + (i + 1) + " should not be empty");
        }
    }
}