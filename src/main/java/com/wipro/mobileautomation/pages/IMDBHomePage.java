package com.wipro.mobileautomation.pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.TouchAction;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class IMDBHomePage {
    private AppiumDriver driver;
    private WebDriverWait wait;
    
    // Locators
    private final By searchBarLocator = By.id("com.imdb.mobile:id/search_src_text");
    private final By searchButtonLocator = By.id("com.imdb.mobile:id/search_button");
    private final By searchResultsLocator = By.id("com.imdb.mobile:id/search_results_list");
    private final By rateThisButtonLocator = By.xpath("//android.widget.Button[contains(@text, 'Rate this')]");
    private final By signInWithFacebookLocator = By.xpath("//android.widget.Button[contains(@text, 'Facebook')]");
    private final By facebookUnavailableHeaderLocator = By.xpath("//android.widget.TextView[contains(@text, 'Sign in with Facebook unavailable')]");
    private final By menuButtonLocator = By.id("com.imdb.mobile:id/navigation_drawer_icon");
    private final By top10MenuItemLocator = By.xpath("//android.widget.TextView[contains(@text, 'Top 10 in IMDb this week')]");
    private final By movieRatingLocator = By.id("com.imdb.mobile:id/movie_rating");
    private final By movieTitleLocator = By.id("com.imdb.mobile:id/movie_title");
    private final By top10MovieLocatorFormat = By.xpath("//android.widget.TextView[contains(@resource-id, 'com.imdb.mobile:id/list_item_title')]");
    
    public IMDBHomePage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    /**
     * Search for a movie by name and optional year
     * @param movieName The name of the movie to search for
     * @param year Optional year of the movie release
     */
    public void searchMovie(String movieName, String year) {
        // Click on search icon if needed
        wait.until(ExpectedConditions.elementToBeClickable(searchButtonLocator)).click();
        
        // Enter search text
        WebElement searchBar = wait.until(ExpectedConditions.elementToBeClickable(searchBarLocator));
        searchBar.clear();
        searchBar.sendKeys(movieName + (year != null ? " " + year : ""));
        
        // Submit search
        driver.executeScript("mobile: performEditorAction", java.util.Collections.singletonMap("action", "search"));
        
        // Wait for search results
        wait.until(ExpectedConditions.presenceOfElementLocated(searchResultsLocator));
        
        // Click on the first result
        driver.findElements(By.xpath("//android.widget.TextView[contains(@text, '" + movieName + "')]")).get(0).click();
    }

    /**
     * Click on the Rate This Movie button
     */
    public void clickRateThisMovie() {
        wait.until(ExpectedConditions.elementToBeClickable(rateThisButtonLocator)).click();
    }

    /**
     * Click on Sign In with Facebook button
     */
    public void clickSignInWithFacebook() {
        wait.until(ExpectedConditions.elementToBeClickable(signInWithFacebookLocator)).click();
    }

    /**
     * Check if the Facebook unavailable page is displayed
     * @return true if the page is displayed, false otherwise
     */
    public boolean isFacebookUnavailablePageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(facebookUnavailableHeaderLocator)).isDisplayed();
    }
    
    /**
     * Navigate to Top 10 in IMDb this week
     */
    public void navigateToTop10ThisWeek() {
        // Open menu
        wait.until(ExpectedConditions.elementToBeClickable(menuButtonLocator)).click();
        
        // Click on Top 10 in IMDb this week
        wait.until(ExpectedConditions.elementToBeClickable(top10MenuItemLocator)).click();
    }
    
    /**
     * Get the movie at the specified position in the Top 10 list
     * @param position Position in the list (1-10)
     * @return Movie name at the specified position
     */
    public String getMovieAtPosition(int position) {
        // Adjust position for XPath (1-based to 0-based)
        int adjustedPosition = position - 1;
        
        // Construct XPath for the movie at the specified position
        String xpath = "(//android.widget.TextView[contains(@resource-id, 'com.imdb.mobile:id/movie_title')])" + "[" + position + "]";
        
        // Wait for the element to be visible and get its text
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath))).getText();
    }
    
    /**
     * Get the rating of the currently displayed movie
     * @return Rating as a double
     */
    public double getMovieRating() {
        String ratingText = wait.until(ExpectedConditions.visibilityOfElementLocated(movieRatingLocator)).getText();
        // Parse rating text to double (e.g., "7.5/10" to 7.5)
        try {
            return Double.parseDouble(ratingText.split("/")[0]);
        } catch (Exception e) {
            System.out.println("Error parsing rating: " + ratingText);
            return 0.0;
        }
    }
    
    /**
     * Click on a movie in the search results
     * @param index Index of the movie to click (0-based)
     */
    public void clickOnMovie(int index) {
        List<WebElement> searchResults = driver.findElements(By.xpath("//android.widget.TextView[contains(@resource-id, 'com.imdb.mobile:id/list_item_title')]"));
        if (index < searchResults.size()) {
            searchResults.get(index).click();
        } else {
            throw new IndexOutOfBoundsException("Movie index out of range: " + index);
        }
    }
    
    /**
     * Scroll down on the screen
     */
    private void scrollDown() {
        Dimension size = driver.manage().window().getSize();
        int startX = size.width / 2;
        int startY = (int) (size.height * 0.8);
        int endY = (int) (size.height * 0.2);
        
        // In Appium Java Client 8.x, we need to use different approach for gestures
        // Using JavascriptExecutor to perform swipe
        java.util.Map<String, Object> params = new java.util.HashMap<>();
        params.put("startX", startX);
        params.put("startY", startY);
        params.put("endX", startX);
        params.put("endY", endY);
        params.put("duration", 500);
        driver.executeScript("mobile: swipe", params);
    }
    
    /**
     * Overloaded method to search for a movie by name only
     * @param movieName The name of the movie to search for
     */
    public void searchMovie(String movieName) {
        searchMovie(movieName, null);
    }
    
    /**
     * Click on a movie by name
     * @param movieName Name of the movie to click
     */
    public void clickOnMovie(String movieName) {
        String xpath = "//android.widget.TextView[contains(@text, '" + movieName + "')]";
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath))).click();
    }
}
