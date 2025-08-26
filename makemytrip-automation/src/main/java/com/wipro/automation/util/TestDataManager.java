package com.wipro.automation.util;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Properties;

public class TestDataManager {
    private static Properties testData;
    private static final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    
    static {
        testData = new Properties();
        try {
            FileInputStream fis = new FileInputStream("src/test/resources/testdata.properties");
            testData.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public static String getFutureDate(int monthsAhead, int daysToAdd) {
        LocalDate date = LocalDate.now().plusMonths(monthsAhead).plusDays(daysToAdd);
        return date.format(dateFormatter);
    }
    
    public static String getTestData(String key) {
        return testData.getProperty(key);
    }
    
    public static String[][] getCitiesData() {
        return new String[][] {
            {"Mumbai", "New Delhi"},
            {"Bangalore", "Chennai"},
            {"Hyderabad", "Kolkata"}
        };
    }
}
