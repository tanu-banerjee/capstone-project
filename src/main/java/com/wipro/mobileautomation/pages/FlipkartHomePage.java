package com.wipro.mobileautomation.pages;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.TouchAction;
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

public class FlipkartHomePage {
    private AppiumDriver driver;
    private WebDriverWait wait;
    
    // Locators
    private final By loginUsernameLocator = By.id("com.flipkart.android:id/et_username");
    private final By loginPasswordLocator = By.id("com.flipkart.android:id/et_password");
    private final By loginButtonLocator = By.id("com.flipkart.android:id/btn_login");
    private final By profileIconLocator = By.id("com.flipkart.android:id/profile_icon");
    private final By menuCategoriesLocator = By.xpath("//android.widget.TextView[@text='Categories']");
    private final By sportsBooksMoreLocator = By.xpath("//android.widget.TextView[@text='Sports, Books & More']");
    private final By booksLocator = By.xpath("//android.widget.TextView[@text='Books']");
    private final By selfHelpLocator = By.xpath("//android.widget.TextView[@text='Self-Help']");
    private final By sortByButtonLocator = By.id("com.flipkart.android:id/sort_button");
    private final By priceHighToLowLocator = By.xpath("//android.widget.TextView[@text='Price -- High to Low']");
    private final By newestFirstLocator = By.xpath("//android.widget.TextView[@text='Newest First']");
    private final By buyNowButtonLocator = By.id("com.flipkart.android:id/buy_now_button");
    private final By deliverHereButtonLocator = By.id("com.flipkart.android:id/deliver_here_button");
    private final By manageAddressesLocator = By.xpath("//android.widget.TextView[@text='Manage Addresses']");
    private final By addNewAddressLocator = By.xpath("//android.widget.TextView[@text='Add a new address']");
    private final By nameFieldLocator = By.id("com.flipkart.android:id/name_field");
    private final By phoneFieldLocator = By.id("com.flipkart.android:id/phone_field");
    private final By pincodeFieldLocator = By.id("com.flipkart.android:id/pincode_field");
    private final By addressFieldLocator = By.id("com.flipkart.android:id/address_field");
    private final By cityFieldLocator = By.id("com.flipkart.android:id/city_field");
    private final By stateFieldLocator = By.id("com.flipkart.android:id/state_field");
    private final By saveAddressButtonLocator = By.id("com.flipkart.android:id/save_address_button");
    private final By womenCategoryLocator = By.xpath("//android.widget.TextView[@text='Women']");
    private final By clothingLocator = By.xpath("//android.widget.TextView[@text='Clothing']");
    private final By ethnicWearLocator = By.xpath("//android.widget.TextView[@text='Ethnic Wear']");
    private final By sareeLocator = By.xpath("//android.widget.TextView[@text='Saree']");

    public FlipkartHomePage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    /**
     * Sign in to Flipkart with username and password
     * @param username Username or email
     * @param password Password
     */
    public void signIn(String username, String password) {
        // Handle any initial popups if needed
        dismissInitialPopups();
        
        // Enter login credentials
        wait.until(ExpectedConditions.elementToBeClickable(loginUsernameLocator)).sendKeys(username);
        wait.until(ExpectedConditions.elementToBeClickable(loginPasswordLocator)).sendKeys(password);
        wait.until(ExpectedConditions.elementToBeClickable(loginButtonLocator)).click();
    }

    /**
     * Check if login was successful
     * @return true if login was successful, false otherwise
     */
    public boolean isLoginSuccessful() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(profileIconLocator)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Navigate to Books category via Sports, Books & More
     */
    public void navigateToBooks() {
        // Click on Categories if needed
        try {
            wait.until(ExpectedConditions.elementToBeClickable(menuCategoriesLocator)).click();
        } catch (Exception e) {
            // Categories might already be visible
        }
        
        // Click on Sports, Books & More
        wait.until(ExpectedConditions.elementToBeClickable(sportsBooksMoreLocator)).click();
        
        // Click on Books
        wait.until(ExpectedConditions.elementToBeClickable(booksLocator)).click();
    }
    
    /**
     * Navigate to Self-Help books
     */
    public void navigateToSelfHelpBooks() {
        wait.until(ExpectedConditions.elementToBeClickable(selfHelpLocator)).click();
    }
    
    /**
     * Sort books by Price High to Low
     */
    public void sortByPriceHighToLow() {
        wait.until(ExpectedConditions.elementToBeClickable(sortByButtonLocator)).click();
        wait.until(ExpectedConditions.elementToBeClickable(priceHighToLowLocator)).click();
    }
    
    /**
     * Sort books by Newest First
     */
    public void sortByNewestFirst() {
        wait.until(ExpectedConditions.elementToBeClickable(sortByButtonLocator)).click();
        wait.until(ExpectedConditions.elementToBeClickable(newestFirstLocator)).click();
    }
    
    /**
     * Select a book by index (0-based)
     * @param index Index of the book to select
     */
    public void selectBook(int index) {
        List<WebElement> books = driver.findElements(By.xpath("//android.widget.TextView[contains(@resource-id, 'com.flipkart.android:id/product_title')]"));
        if (index < books.size()) {
            books.get(index).click();
        } else {
            throw new IndexOutOfBoundsException("Book index out of range: " + index);
        }
    }
    
    /**
     * Click Buy Now button
     */
    public void clickBuyNow() {
        wait.until(ExpectedConditions.elementToBeClickable(buyNowButtonLocator)).click();
    }
    
    /**
     * Check if Deliver Here button is displayed
     * @return true if button is displayed, false otherwise
     */
    public boolean isDeliverHereButtonDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(deliverHereButtonLocator)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Navigate to profile
     */
    public void navigateToProfile() {
        wait.until(ExpectedConditions.elementToBeClickable(profileIconLocator)).click();
    }
    
    /**
     * Navigate to Manage Addresses
     */
    public void navigateToManageAddresses() {
        wait.until(ExpectedConditions.elementToBeClickable(manageAddressesLocator)).click();
    }
    
    /**
     * Add a new address
     * @param name Name
     * @param phone Phone number
     * @param pincode Pincode/ZIP
     * @param address Address line
     * @param city City
     * @param state State
     */
    public void addNewAddress(String name, String phone, String pincode, String address, String city, String state) {
        wait.until(ExpectedConditions.elementToBeClickable(addNewAddressLocator)).click();
        
        wait.until(ExpectedConditions.elementToBeClickable(nameFieldLocator)).sendKeys(name);
        wait.until(ExpectedConditions.elementToBeClickable(phoneFieldLocator)).sendKeys(phone);
        wait.until(ExpectedConditions.elementToBeClickable(pincodeFieldLocator)).sendKeys(pincode);
        wait.until(ExpectedConditions.elementToBeClickable(addressFieldLocator)).sendKeys(address);
        wait.until(ExpectedConditions.elementToBeClickable(cityFieldLocator)).sendKeys(city);
        wait.until(ExpectedConditions.elementToBeClickable(stateFieldLocator)).sendKeys(state);
        
        // Scroll down to save button if needed
        scrollDown();
        
        wait.until(ExpectedConditions.elementToBeClickable(saveAddressButtonLocator)).click();
    }
    
    /**
     * Verify if address is updated under Manage Addresses
     * @param addressText Text to look for in the address
     * @return true if address is found, false otherwise
     */
    public boolean isAddressUpdated(String addressText) {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//android.widget.TextView[contains(@text, '" + addressText + "')]"))).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Navigate to Women's Clothing
     */
    public void navigateToWomensClothing() {
        // Click on Categories if needed
        try {
            wait.until(ExpectedConditions.elementToBeClickable(menuCategoriesLocator)).click();
        } catch (Exception e) {
            // Categories might already be visible
        }
        
        // Click on Women
        wait.until(ExpectedConditions.elementToBeClickable(womenCategoryLocator)).click();
        
        // Click on Clothing
        wait.until(ExpectedConditions.elementToBeClickable(clothingLocator)).click();
    }
    
    /**
     * Navigate to Ethnic Wear > Saree
     */
    public void navigateToSarees() {
        wait.until(ExpectedConditions.elementToBeClickable(ethnicWearLocator)).click();
        wait.until(ExpectedConditions.elementToBeClickable(sareeLocator)).click();
    }
    
    /**
     * Select a saree by index (0-based)
     * @param index Index of the saree to select
     */
    public void selectSaree(int index) {
        List<WebElement> sarees = driver.findElements(By.xpath("//android.widget.TextView[contains(@resource-id, 'com.flipkart.android:id/product_title')]"));
        if (index < sarees.size()) {
            sarees.get(index).click();
        } else {
            throw new IndexOutOfBoundsException("Saree index out of range: " + index);
        }
    }
    
    /**
     * Select a color option
     * @param colorIndex Index of the color to select (0-based)
     */
    public void selectColor(int colorIndex) {
        List<WebElement> colors = driver.findElements(By.xpath("//android.widget.TextView[contains(@resource-id, 'com.flipkart.android:id/color_option')]"));
        if (colorIndex < colors.size()) {
            colors.get(colorIndex).click();
        } else {
            throw new IndexOutOfBoundsException("Color index out of range: " + colorIndex);
        }
    }
    
    /**
     * Dismiss any initial popups that might appear
     */
    private void dismissInitialPopups() {
        try {
            // Try to find and click on close buttons or skip buttons
            List<WebElement> closeButtons = driver.findElements(By.xpath("//android.widget.Button[contains(@text, 'CLOSE') or contains(@text, 'Skip') or contains(@text, 'Not now')]"));
            if (!closeButtons.isEmpty()) {
                closeButtons.get(0).click();
            }
        } catch (Exception e) {
            // Ignore if no popups found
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
}
