package com.wipro.automation.pages;

import com.wipro.automation.base.TestBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class HomePage extends TestBase {
    @FindBy(xpath = "//li[@data-cy='roundTrip']")
    private WebElement roundTripRadio;
    
    @FindBy(css = "li[data-cy='roundTrip']")
    private WebElement roundTripRadioCSS;
    
    @FindBy(xpath = "//span[text()='Round Trip']/parent::li")
    private WebElement roundTripByText;
    
    @FindBy(xpath = "//label[@for='fromCity']")
    private WebElement fromCity;
    
    @FindBy(xpath = "//label[@for='toCity']")
    private WebElement toCity;
    
    @FindBy(xpath = "//a[contains(@class,'primaryBtn')]")
    private WebElement searchButton;
    
    @FindBy(xpath = "//div[contains(@class,'fsw_inputBox dates')]")
    private WebElement departureDate;
    
    @FindBy(xpath = "(//div[contains(@class,'fsw_inputBox dates')])[2]")
    private WebElement returnDate;
    
    @FindBy(xpath = "//div[contains(@class,'fsw_inputBox flightTravllers')]")
    private WebElement travellerClass;
    
    @FindBy(xpath = "//span[@class='langCardClose']")
    private WebElement popupClose;
    
    @FindBy(xpath = "//input[@id='fromCity']")
    private WebElement fromCityInput;
    
    @FindBy(xpath = "//input[@id='toCity']")
    private WebElement toCityInput;
    
    @FindBy(css = "ul.react-autosuggest__suggestions-list li")
    private List<WebElement> cityList;
    
    @FindBy(css = ".DayPicker-Day")
    private List<WebElement> datePicker;
    
    @FindBy(css = "button[class*='filterButton']")
    private WebElement filterButton;
    
    @FindBy(css = "span[class*='checkmarkOuter']")
    private List<WebElement> filterCheckboxes;
    
    @FindBy(css = "div[class*='priceListingCard']")
    private List<WebElement> flightPriceCards;
    
    @FindBy(xpath = "//div[contains(@class,'fsw_inputBox flightTravllers')]")
    private WebElement travelersSelection;
    
    @FindBy(xpath = "//li[@data-cy='adults-1']/following-sibling::li")
    private WebElement adultIncrement;
    
    @FindBy(xpath = "//li[@data-cy='children-0']/following-sibling::li")
    private WebElement childrenIncrement;
    
    @FindBy(xpath = "//li[@data-cy='infants-0']/following-sibling::li")
    private WebElement infantIncrement;
    
    @FindBy(xpath = "//button[text()='APPLY']")
    private WebElement applyButton;
    
    private WebDriverWait wait;
    
    public HomePage() {
        super();
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(
            Integer.parseInt(properties.getProperty("explicit.wait", "10"))));
    }
    
    public void selectRoundTrip() {
        WebDriverWait moderateWait = new WebDriverWait(driver, Duration.ofSeconds(3));
        // Wait for overlays to disappear before clicking
        try { moderateWait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("hsBackDrop"))); } catch (Exception ex) {}
        try { moderateWait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("animation-overlay"))); } catch (Exception ex) {}
        // Log element state
        try {
            WebElement element = driver.findElement(By.xpath("//li[@data-cy='roundTrip']"));
            logStep("Round Trip element displayed: " + element.isDisplayed() + ", enabled: " + element.isEnabled());
        } catch (Exception ex) {
            logStep("Round Trip element not found: " + ex.getMessage());
        }
        // Try standard click, then JavaScript click
        try {
            moderateWait.until(ExpectedConditions.elementToBeClickable(roundTripRadio)).click();
            logStep("Selected Round Trip using primary xpath locator");
            try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
        } catch (Exception ex1) {
            try {
                WebElement element = driver.findElement(By.xpath("//li[@data-cy='roundTrip']"));
                ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
                logStep("Selected Round Trip using JavaScript click");
                try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
            } catch (Exception ex2) {
                logStep("Failed to select Round Trip: " + ex2.getMessage());
            }
        }
        // Wait for overlays to disappear after clicking
        try { moderateWait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("hsBackDrop"))); } catch (Exception ex) {}
        try { moderateWait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("animation-overlay"))); } catch (Exception ex) {}
    }
    
    public void selectFromCity(String city) {
        WebDriverWait moderateWait = new WebDriverWait(driver, Duration.ofSeconds(2));
        // Wait for overlays to disappear before clicking
        try { moderateWait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("hsBackDrop"))); } catch (Exception e) {}
        try { moderateWait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("animation-overlay"))); } catch (Exception e) {}
        // Try JavaScript click first, then fallback to standard click
        try {
            WebElement element = driver.findElement(By.xpath("//label[@for='fromCity']"));
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
            logStep("Clicked on fromCity using JavaScript");
        } catch (Exception e1) {
            try {
                moderateWait.until(ExpectedConditions.elementToBeClickable(fromCity)).click();
                logStep("Clicked on fromCity label (fallback)");
            } catch (Exception e2) {
                logStep("Could not click fromCity label: " + e2.getMessage());
            }
        }
        // Enter city name using JavaScript first, then fallback
        try {
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                "arguments[0].value=arguments[1];", fromCityInput, city);
            logStep("Set city name using JavaScript: " + city);
        } catch (Exception e1) {
            try {
                moderateWait.until(ExpectedConditions.elementToBeClickable(fromCityInput)).clear();
                moderateWait.until(ExpectedConditions.elementToBeClickable(fromCityInput)).sendKeys(city);
                logStep("Entered city name using standard approach: " + city);
            } catch (Exception e2) {
                logStep("Failed to enter city name: " + e2.getMessage());
            }
        }
        
        // Wait for suggestions and select city
        waitAndSelectCity(city);
    }
    
    public void selectToCity(String city) {
        WebDriverWait moderateWait = new WebDriverWait(driver, Duration.ofSeconds(3));
        try {
            moderateWait.until(ExpectedConditions.elementToBeClickable(toCity)).click();
            logStep("Clicked on toCity label");
            try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
        } catch (Exception ex1) {
            try {
                moderateWait.until(ExpectedConditions.elementToBeClickable(toCityInput)).click();
                logStep("Clicked directly on toCity input");
                try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
            } catch (Exception ex2) {
                logStep("All attempts to click toCity failed: " + ex2.getMessage());
            }
        }
        try {
            moderateWait.until(ExpectedConditions.elementToBeClickable(toCityInput)).clear();
            moderateWait.until(ExpectedConditions.elementToBeClickable(toCityInput)).sendKeys(city);
            logStep("Entered destination city name: " + city);
            try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
        } catch (Exception ex3) {
            logStep("Could not enter destination city name: " + ex3.getMessage());
        }
        try {
            // Replaced Thread.sleep(300) with a short dynamic wait for city suggestions
            moderateWait.until(ExpectedConditions.visibilityOfAllElements(cityList));
            try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
        } catch (Exception ex4) {
            // No action needed
        }
    }

    public List<String[]> captureCityList(boolean isSource) {
        List<String[]> cityDetails = new ArrayList<>();
        try {
            for (WebElement cityElement : cityList) {
                String cityCode = cityElement.getAttribute("data-cy");
                String cityName = cityElement.findElement(By.cssSelector(".font14")) != null ? cityElement.findElement(By.cssSelector(".font14")).getText() : "";
                String airportName = cityElement.findElement(By.cssSelector(".airportName")) != null ? cityElement.findElement(By.cssSelector(".airportName")).getText() : "";
                cityDetails.add(new String[]{cityCode, cityName, airportName});
            }
            logStep("Captured " + (isSource ? "source" : "destination") + " city list");
        } catch (Exception e) {
            logStep("Error capturing city list: " + e.getMessage());
        }
        return cityDetails;
    }

    public void selectDates(String departure, String returnDateStr) {
        // Click departure date picker
        try {
            departureDate.click();
            logStep("Clicked departure date picker");
            try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
        } catch (Exception e) {
            logStep("Could not click departure date picker: " + e.getMessage());
        }
        // Select departure date
        selectDateFromPicker(departure);
        // Click return date picker
        try {
            returnDate.click();
            logStep("Clicked return date picker");
            try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
        } catch (Exception e) {
            logStep("Could not click return date picker: " + e.getMessage());
        }
        // Select return date
        selectDateFromPicker(returnDateStr);
    }

    private void selectDateFromPicker(String dateStr) {
        for (WebElement dateElem : datePicker) {
            if (dateElem.getAttribute("aria-label") != null && dateElem.getAttribute("aria-label").contains(dateStr)) {
                dateElem.click();
                logStep("Selected date: " + dateStr);
                try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
                break;
            }
        }
    }

    public void selectTravellerAndClass(int travellers, String travelClass) {
        try {
            travelersSelection.click();
            logStep("Clicked traveller selection");
            try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
            // Select number of travellers
            for (int i = 1; i < travellers; i++) {
                adultIncrement.click();
                try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
            }
            // Select class
            WebElement classOption = driver.findElement(By.xpath("//span[text()='" + travelClass + "']"));
            classOption.click();
            try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
            applyButton.click();
            logStep("Selected " + travellers + " traveller(s) and class: " + travelClass);
            try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
        } catch (Exception e) {
            logStep("Error selecting traveller/class: " + e.getMessage());
        }
    }

    public void clickSearchButton() {
        try {
            searchButton.click();
            logStep("Clicked search button");
            try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
        } catch (Exception e) {
            logStep("Could not click search button: " + e.getMessage());
        }
    }

    public long capturePageLoadTime() {
        try {
            Object loadTime = ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("return window.performance.timing.loadEventEnd - window.performance.timing.navigationStart;");
            logStep("Captured page load time: " + loadTime);
            return Long.parseLong(loadTime.toString());
        } catch (Exception e) {
            logStep("Error capturing page load time: " + e.getMessage());
            return -1;
        }
    }

    public List<Map<String, String>> getFlightDetails(String airline) {
        List<Map<String, String>> flights = new ArrayList<>();
        try {
            for (WebElement card : flightPriceCards) {
                String flightName = card.findElement(By.cssSelector(".airlineName")) != null ? card.findElement(By.cssSelector(".airlineName")).getText() : "";
                if (flightName.contains(airline)) {
                    Map<String, String> details = new HashMap<>();
                    details.put("flightNumber", card.findElement(By.cssSelector(".flightNumber")) != null ? card.findElement(By.cssSelector(".flightNumber")).getText() : "");
                    details.put("price", card.findElement(By.cssSelector(".priceSection .actual-price")) != null ? card.findElement(By.cssSelector(".priceSection .actual-price")).getText() : "");
                    details.put("departure", card.findElement(By.cssSelector(".dept-time")) != null ? card.findElement(By.cssSelector(".dept-time")).getText() : "");
                    details.put("arrival", card.findElement(By.cssSelector(".arr-time")) != null ? card.findElement(By.cssSelector(".arr-time")).getText() : "");
                    details.put("duration", card.findElement(By.cssSelector(".duration")) != null ? card.findElement(By.cssSelector(".duration")).getText() : "");
                    flights.add(details);
                }
            }
            logStep("Extracted flight details for airline: " + airline);
        } catch (Exception e) {
            logStep("Error extracting flight details: " + e.getMessage());
        }
        return flights;
    }

    public void bookCheapestFlight(String airline) {
        // Find and book the cheapest flight for the given airline
        List<Map<String, String>> flights = getFlightDetails(airline);
        Map<String, String> cheapest = null;
        int minPrice = Integer.MAX_VALUE;
        for (Map<String, String> flight : flights) {
            String priceStr = flight.get("price").replaceAll("[^0-9]", "");
            int price = priceStr.isEmpty() ? Integer.MAX_VALUE : Integer.parseInt(priceStr);
            if (price < minPrice) {
                minPrice = price;
                cheapest = flight;
            }
        }
        if (cheapest != null) {
            // Click book button for the cheapest flight
            try {
                WebElement bookBtn = driver.findElement(By.xpath("//div[contains(text(),'" + cheapest.get("flightNumber") + "')]/ancestor::div[contains(@class,'priceListingCard')]//button[contains(text(),'Book')]"));
                bookBtn.click();
                logStep("Clicked book button for cheapest " + airline + " flight");
            } catch (Exception e) {
                logStep("Error clicking book button: " + e.getMessage());
            }
        }
    }

    public void selectXpressFlexPlan() {
        try {
            WebElement flexPlan = driver.findElement(By.xpath("//span[contains(text(),'Xpress Flex')]/ancestor::div[contains(@class,'flexPlanCard')]//button"));
            flexPlan.click();
            logStep("Selected Xpress Flex plan");
        } catch (Exception ex) {
            logStep("Error selecting Xpress Flex plan: " + ex.getMessage());
        }
    }

    public void handlePriceIncreasePopup() {
        try {
            WebElement pricePopup = driver.findElement(By.xpath("//div[contains(@class,'priceIncreasePopup')]"));
            if (pricePopup.isDisplayed()) {
                String increaseAmount = pricePopup.findElement(By.cssSelector(".increaseAmount")) != null ? pricePopup.findElement(By.cssSelector(".increaseAmount")).getText() : "";
                logStep("Price increase popup detected. Increase amount: " + increaseAmount);
                WebElement okBtn = pricePopup.findElement(By.xpath(".//button[text()='OK']"));
                okBtn.click();
            }
        } catch (Exception e) {
            logStep("No price increase popup detected or error handling popup: " + e.getMessage());
        }
    }
    
    private void waitAndSelectCity(String city) {
        WebDriverWait cityWait = new WebDriverWait(driver, Duration.ofSeconds(3));
        try {
            cityWait.until(ExpectedConditions.visibilityOfAllElements(cityList));
            for (WebElement cityElement : cityList) {
                String cityText = cityElement.getText();
                if (cityText != null && cityText.toLowerCase().contains(city.toLowerCase())) {
                    cityElement.click();
                    logStep("Selected city from suggestions: " + cityText);
                    return;
                }
            }
            logStep("City not found in suggestions: " + city);
        } catch (Exception e) {
            logStep("Error selecting city from suggestions: " + e.getMessage());
        }
    }
    
    protected void logStep(String message) {
        String timestamp = java.time.LocalTime.now().toString();
        System.out.println("[" + timestamp + "] " + message);
        // If you have a logger, you can also log with timestamp
        // logger.info("[" + timestamp + "] " + message);
    }
}
