
package com.Restaurant.RestaurantTests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class BaseRestaurantTest {

    protected static WebDriver driver;

    // Open browser only once before the complete test suite
    @BeforeSuite
    public void setUp() {

        driver = new EdgeDriver();

        driver.manage().window().maximize();

        driver.get("file:///C:/Users/Janavi%20Gowari/OneDrive/project/dummy%20website/restaurant.html");

        System.out.println("=================================");
        System.out.println("FoodieHub Restaurant Website Opened");
        System.out.println("=================================");
    }

    // Close browser after all test cases finish
    @AfterSuite
    public void close() {

        if (driver != null) {

            driver.quit();

            System.out.println("=================================");
            System.out.println("FoodieHub Website Closed");
            System.out.println("=================================");
        }
    }
}
