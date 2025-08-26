package com.wipro.mobileui.pages;

import com.wipro.mobileui.base.MobileTestBase;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class MobileHomePage extends MobileTestBase {
    private AppiumDriver driver;
    private WebDriverWait wait;

    public MobileHomePage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(
            Integer.parseInt(properties.getProperty("explicit.wait", "8"))));
    }
    
    private void log(String message) {
        System.out.println("[MobileHomePage] " + message);
    }

    public void closePopup() {
        log("Attempting to close initial popup");
        try {
            // Wait for popup to appear with a shorter timeout
             WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
             WebElement closeBtn = shortWait.until(
                 ExpectedConditions.elementToBeClickable(By.xpath("//span[@class='langCardClose']")));
            closeBtn.click();
            log("Popup closed successfully");
        } catch (Exception e) {
            log("No popup appeared or failed to close: " + e.getMessage());
            // Popup not present or couldn't be closed
        }
        
        // Handle any other popups that might appear
        try {
            WebElement loginPopupClose = new WebDriverWait(driver, Duration.ofSeconds(3))
                 .until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@class='commonModal__close']")));
            loginPopupClose.click();
            log("Login popup closed");
        } catch (Exception e) {
            // Login popup not present
        }
    }

    public void selectRoundTrip() {
        log("Selecting Round Trip option");
        try {
            WebElement roundTripOption = wait.until(
                 ExpectedConditions.elementToBeClickable(By.xpath("//li[@data-cy='roundTrip']")));
            roundTripOption.click();
            log("Round Trip selected successfully");
        } catch (Exception e) {
            log("Failed to select Round Trip: " + e.getMessage());
            // Try alternative selector
            try {
                WebElement altRoundTrip = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Round Trip']/parent::li")));
                altRoundTrip.click();
                log("Round Trip selected using alternative selector");
            } catch (Exception ex) {
                log("All attempts to select Round Trip failed");
                throw new RuntimeException("Could not select Round Trip option", ex);
            }
        }
    }

    public void selectFromCity(String city) {
        log("Selecting From city: " + city);
        try {
            // Click on From field
            WebElement fromField = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='From']")));
            fromField.click();
            log("Clicked on From field");
            
            // Enter city name
            WebElement fromInput = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("input[placeholder='From']")));
            fromInput.clear();
            fromInput.sendKeys(city);
            log("Entered city name: " + city);
            
            // Wait for suggestions and select the city
            try {
                Thread.sleep(1000); // Brief pause for suggestions to load
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            
            // Try multiple selectors to find the city
            try {
                WebElement cityOption = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath("//p[contains(text(),'" + city + "')]")));
                cityOption.click();
                log("Selected city from dropdown");
            } catch (Exception e) {
                log("Failed to select city with first selector: " + e.getMessage());
                // Try alternative selector
                try {
                    WebElement altCityOption = wait.until(
                        ExpectedConditions.elementToBeClickable(
                            By.xpath("//div[contains(@class,'react-autosuggest__suggestion')]//p[contains(text(),'" + city + "')]"))); 
                    altCityOption.click();
                    log("Selected city using alternative selector");
                } catch (Exception ex) {
                    log("All attempts to select From city failed");
                    throw new RuntimeException("Could not select From city: " + city, ex);
                }
            }
        } catch (Exception e) {
            log("Error in selectFromCity: " + e.getMessage());
            throw new RuntimeException("Failed to select From city", e);
        }
    }

    public void selectToCity(String city) {
        log("Selecting To city: " + city);
        try {
            // Click on To field
            WebElement toField = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='To']")));
            toField.click();
            log("Clicked on To field");
            
            // Enter city name
            WebElement toInput = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("input[placeholder='To']")));
            toInput.clear();
            toInput.sendKeys(city);
            log("Entered city name: " + city);
            
            // Wait for suggestions and select the city
            try {
                Thread.sleep(1000); // Brief pause for suggestions to load
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            
            // Try multiple selectors to find the city
            try {
                WebElement cityOption = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath("//p[contains(text(),'" + city + "')]")));
                cityOption.click();
                log("Selected city from dropdown");
            } catch (Exception e) {
                log("Failed to select city with first selector: " + e.getMessage());
                // Try alternative selector
                try {
                    WebElement altCityOption = wait.until(
                        ExpectedConditions.elementToBeClickable(
                            By.xpath("//div[contains(@class,'react-autosuggest__suggestion')]//p[contains(text(),'" + city + "')]"))); 
                    altCityOption.click();
                    log("Selected city using alternative selector");
                } catch (Exception ex) {
                    log("All attempts to select To city failed");
                    throw new RuntimeException("Could not select To city: " + city, ex);
                }
            }
        } catch (Exception e) {
            log("Error in selectToCity: " + e.getMessage());
            throw new RuntimeException("Failed to select To city", e);
        }
    }

    public void selectDates() {
        selectDates(7, 14); // Default: depart in 7 days, return in 14 days
    }
    
    public void selectDates(int departAfterDays, int returnAfterDays) {
        log("Selecting dates: depart after " + departAfterDays + " days, return after " + returnAfterDays + " days");
        
        try {
            // Click on departure date field
            WebElement dateField = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(@class,'fsw_inputBox dates')]")));
            dateField.click();
            log("Clicked on date field");
            
            // Calculate dates
            LocalDate today = LocalDate.now();
            LocalDate departDate = today.plusDays(departAfterDays);
            LocalDate returnDate = today.plusDays(returnAfterDays);
            
            // Format for comparison with calendar
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d");
            String departDay = departDate.format(formatter);
            String returnDay = returnDate.format(formatter);
            
            // Select departure date
            try {
                String departXpath = String.format("//div[contains(@class,'DayPicker-Day') and contains(@aria-label,'%s')]//p[text()='%s']", 
                    departDate.getMonth().toString().substring(0, 3), departDay);
                WebElement departElement = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath(departXpath)));
                departElement.click();
                log("Selected departure date: " + departDate);
            } catch (Exception e) {
                log("Failed to select departure date with specific selector: " + e.getMessage());
                // Fallback: try to select any available date
                try {
                    WebElement anyDate = wait.until(
                        ExpectedConditions.elementToBeClickable(
                            By.xpath("//div[contains(@class,'DayPicker-Day--selected')]")));
                    anyDate.click();
                    log("Selected an available departure date");
                } catch (Exception ex) {
                    log("All attempts to select departure date failed");
                }
            }
            
            // Select return date
            try {
                String returnXpath = String.format("//div[contains(@class,'DayPicker-Day') and contains(@aria-label,'%s')]//p[text()='%s']", 
                    returnDate.getMonth().toString().substring(0, 3), returnDay);
                WebElement returnElement = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath(returnXpath)));
                returnElement.click();
                log("Selected return date: " + returnDate);
            } catch (Exception e) {
                log("Failed to select return date with specific selector: " + e.getMessage());
                // Fallback: try to select any available date
                try {
                    // Find all available dates and select one that's after the departure date
                    WebElement anyDate = wait.until(
                        ExpectedConditions.elementToBeClickable(
                            By.xpath("(//div[contains(@class,'DayPicker-Day') and not(contains(@class,'disabled'))])[last()]")));
                    anyDate.click();
                    log("Selected an available return date");
                } catch (Exception ex) {
                    log("All attempts to select return date failed");
                }
            }
        } catch (Exception e) {
            log("Error in selectDates: " + e.getMessage());
        }
    }

    public void selectTravellerAndClass() {
        selectTravellerAndClass(1, "Economy"); // Default: 1 adult, Economy class
    }
    
    public void selectTravellerAndClass(int adults, String travelClass) {
        log("Selecting travellers: " + adults + " adults, class: " + travelClass);
        
        try {
            // Click on traveller selection
            WebElement travellerField = wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.xpath("//div[contains(@class,'fsw_inputBox flightTravllers')]")));
            travellerField.click();
            log("Clicked on traveller selection field");
            
            // Select number of adults if different from default (1)
            if (adults > 1) {
                for (int i = 1; i < adults; i++) {
                    try {
                        WebElement adultIncrement = wait.until(
                            ExpectedConditions.elementToBeClickable(
                                By.xpath("//li[@data-cy='adults-1']/following-sibling::li")));
                        adultIncrement.click();
                    } catch (Exception e) {
                        log("Failed to increment adults: " + e.getMessage());
                    }
                }
                log("Selected " + adults + " adults");
            }
            
            // Select travel class
            try {
                WebElement classOption = wait.until(
                    ExpectedConditions.elementToBeClickable(
                        By.xpath("//li[text()='" + travelClass + "']")));
                classOption.click();
                log("Selected travel class: " + travelClass);
            } catch (Exception e) {
                log("Failed to select travel class: " + e.getMessage());
                // Try default Economy class
                try {
                    WebElement economyClass = wait.until(
                        ExpectedConditions.elementToBeClickable(By.xpath("//li[text()='Economy']")));
                    economyClass.click();
                    log("Selected default Economy class");
                } catch (Exception ex) {
                    log("Failed to select any travel class");
                }
            }
            
            // Click Apply button
            try {
                WebElement applyButton = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='APPLY']")));
                applyButton.click();
                log("Clicked Apply button");
            } catch (Exception e) {
                log("Failed to click Apply button: " + e.getMessage());
            }
        } catch (Exception e) {
            log("Error in selectTravellerAndClass: " + e.getMessage());
        }
    }

    public void searchFlights() {
        log("Clicking search button");
        try {
            WebElement searchButton = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(@class,'primaryBtn')]")));
            searchButton.click();
            log("Search button clicked successfully");
            
            // Wait for search results to load
            try {
                wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//div[contains(@class,'listingCard')]")));
                log("Search results loaded successfully");
            } catch (Exception e) {
                log("Timed out waiting for search results: " + e.getMessage());
            }
        } catch (Exception e) {
            log("Failed to click search button: " + e.getMessage());
            // Try alternative selector
            try {
                WebElement altSearchButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(@class,'primaryBtn') or contains(text(),'Search')]"))); 
                altSearchButton.click();
                log("Search button clicked using alternative selector");
            } catch (Exception ex) {
                log("All attempts to click search button failed");
                throw new RuntimeException("Could not click search button", ex);
            }
        }
    }
    
    public boolean areSearchResultsDisplayed() {
        try {
            return !driver.findElements(By.xpath("//div[contains(@class,'listingCard')]")).isEmpty();
        } catch (Exception e) {
            return false;
        }
    }
}
