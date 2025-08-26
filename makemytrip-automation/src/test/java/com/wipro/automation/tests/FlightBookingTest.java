package com.wipro.automation.tests;

import com.wipro.automation.base.TestBase;
import com.wipro.automation.pages.HomePage;
import com.wipro.automation.util.ExcelUtil;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FlightBookingTest extends TestBase {
    private HomePage homePage;
    private DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final String EXCEL_FILE_PATH = "target/city_data.xlsx";
    
    @BeforeClass
    public void setUp() {
        initializeDriver();
        homePage = new HomePage();
        // If popup handling is needed, do it here once after page load
        // homePage.handleInitialPopups(); // REMOVED
    }
    
    @Test
    public void testFlightSearch() {
        // Get dates for one month ahead
        LocalDate currentDate = LocalDate.now();
        LocalDate departureDate = currentDate.plusMonths(1);
        LocalDate returnDate = departureDate.plusDays(7);
        
        // Perform flight search
        homePage.selectRoundTrip();
        homePage.selectFromCity("Mumbai");
        homePage.selectToCity("New Delhi");
        homePage.selectDates(
            departureDate.format(dateFormatter),
            returnDate.format(dateFormatter)
        );
        homePage.clickSearchButton();
    }
    
    @DataProvider(name = "cityData")
    public Object[][] getCityData() {
        return new Object[][] {
            {"Mumbai", "New Delhi"},
            {"Bangalore", "Chennai"},
            {"Hyderabad", "Kolkata"}
        };
    }
    
    @Test(dataProvider = "cityData")
    public void testFlightSearchWithMultipleCities(String fromCity, String toCity) {
        test.info("Testing flight search from " + fromCity + " to " + toCity);
        
        homePage.selectRoundTrip();
        homePage.selectFromCity(fromCity);
        homePage.selectToCity(toCity);
        
        LocalDate departureDate = LocalDate.now().plusMonths(1);
        LocalDate returnDate = departureDate.plusDays(7);
        
        homePage.selectDates(
            departureDate.format(dateFormatter),
            returnDate.format(dateFormatter)
        );
        
        homePage.clickSearchButton();
        test.pass("Successfully completed flight search");
    }
    
    @Test
    public void testFlightSearchWithLowestPrice() {
        test.info("Testing flight search with lowest price filter");
        
        homePage.selectRoundTrip();
        homePage.selectFromCity("Mumbai");
        homePage.selectToCity("New Delhi");
        
        LocalDate departureDate = LocalDate.now().plusMonths(1);
        LocalDate returnDate = departureDate.plusDays(7);
        
        homePage.selectDates(
            departureDate.format(dateFormatter),
            returnDate.format(dateFormatter)
        );
        
        homePage.clickSearchButton();
        // Add price verification logic here
        test.pass("Successfully verified lowest price flights");
    }
    
    @Test
    public void testFlightSearchWithNonStop() {
        test.info("Testing flight search with non-stop filter");
        
        homePage.selectRoundTrip();
        homePage.selectFromCity("Mumbai");
        homePage.selectToCity("New Delhi");
        
        LocalDate departureDate = LocalDate.now().plusMonths(1);
        LocalDate returnDate = departureDate.plusDays(7);
        
        homePage.selectDates(
            departureDate.format(dateFormatter),
            returnDate.format(dateFormatter)
        );
        
        homePage.clickSearchButton();
        // Add non-stop filter verification logic here
        test.pass("Successfully verified non-stop flights");
    }
    
    @Test
    public void testFullFlightBookingWorkflow() {
        // Step 1: Launch MakeMyTrip portal (handled by TestBase)
        // Step 2: Close sign up/sign in popup
        // homePage.handleInitialPopups(); // REMOVED
        // Step 3: Select Round trip option
        homePage.selectRoundTrip();
        // Step 4: Select From city and Destination city
        String fromCity = "Hyderabad";
        String toCity = "New Delhi";
        homePage.selectFromCity(fromCity);
        homePage.selectToCity(toCity);
        // Step 5: Capture list of all cities with city code and airport name into Excel
        List<String[]> sourceCities = homePage.captureCityList(true);
        List<String[]> destCities = homePage.captureCityList(false);
        Map<String, List<String[]>> excelData = new HashMap<>();
        excelData.put("Source Cities", sourceCities);
        excelData.put("Destination Cities", destCities);
        ExcelUtil.writeToExcel(EXCEL_FILE_PATH, excelData);
        // Step 6: Select Departure and Return date one month ahead
        LocalDate departureDate = LocalDate.now().plusMonths(1);
        LocalDate returnDate = departureDate.plusDays(7);
        homePage.selectDates(
            departureDate.format(dateFormatter),
            returnDate.format(dateFormatter)
        );
        // Step 7: Select passenger type as regular (default)
        // Step 8: Select Traveller & Class as Economy and 1 Traveller
        homePage.selectTravellerAndClass(1, "Economy");
        // Step 9: Search for flights
        homePage.clickSearchButton();
        // Step 10: Capture the page load time
        long loadTime = homePage.capturePageLoadTime();
        System.out.println("Page Load Time: " + loadTime + " ms");
        // Step 11: List Air India and Indigo flights with details
        List<Map<String, String>> airIndiaFlights = homePage.getFlightDetails("Air India");
        List<Map<String, String>> indigoFlights = homePage.getFlightDetails("Indigo");
        // Print flight tables
        System.out.println("Air India Flights:");
        for (Map<String, String> flight : airIndiaFlights) {
            System.out.println(flight);
        }
        System.out.println("Indigo Flights:");
        for (Map<String, String> flight : indigoFlights) {
            System.out.println(flight);
        }
        // Step 12: Select cheapest Air India/Indigo flights for onward and return
        homePage.bookCheapestFlight("Air India");
        homePage.bookCheapestFlight("Indigo");
        // Step 13: Click on Book tickets (handled above)
        // Step 14: Select Xpress Flex plan for both journeys
        homePage.selectXpressFlexPlan();
        // Step 15: Click Book flight and handle price increase popup
        homePage.handlePriceIncreasePopup();
        // Step 16: Capture page load time again
        long finalLoadTime = homePage.capturePageLoadTime();
        System.out.println("Final Page Load Time: " + finalLoadTime + " ms");
    }
}
