package com.wipro.mobileautomation.tests;

import com.wipro.mobileautomation.base.MobileTestBase;
import com.wipro.mobileautomation.pages.IMDBHomePage;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

public class IMDBCompareRatingTest extends MobileTestBase {

    /**
     * Test to compare ratings of two movies
     * 1. Search for the first movie
     * 2. Get its rating
     * 3. Go back to search
     * 4. Search for the second movie
     * 5. Get its rating
     * 6. Compare the ratings and print which movie has a higher rating
     */
    @Parameters({"appType", "movie1", "movie2"})
    @Test(groups = {"IMDBTests"})
    public void testCompareMovieRatings(String appType, String movie1, String movie2) {
        IMDBHomePage imdbHomePage = new IMDBHomePage(driver);
        
        // Search for the first movie
        imdbHomePage.searchMovie(movie1);
        imdbHomePage.clickOnMovie(0); // Click on the first search result
        
        // Get the rating of the first movie
        double rating1 = imdbHomePage.getMovieRating();
        System.out.println(movie1 + " rating: " + rating1);
        
        // Go back to search
        driver.navigate().back();
        driver.navigate().back(); // Go back twice to return to the home screen
        
        // Search for the second movie
        imdbHomePage.searchMovie(movie2);
        imdbHomePage.clickOnMovie(0); // Click on the first search result
        
        // Get the rating of the second movie
        double rating2 = imdbHomePage.getMovieRating();
        System.out.println(movie2 + " rating: " + rating2);
        
        // Compare the ratings
        if (rating1 > rating2) {
            System.out.println(movie1 + " has a higher rating than " + movie2);
        } else if (rating2 > rating1) {
            System.out.println(movie2 + " has a higher rating than " + movie1);
        } else {
            System.out.println(movie1 + " and " + movie2 + " have the same rating");
        }
        
        // Assert that ratings were successfully retrieved
        Assert.assertTrue(rating1 > 0, "Rating for " + movie1 + " should be greater than 0");
        Assert.assertTrue(rating2 > 0, "Rating for " + movie2 + " should be greater than 0");
    }
}